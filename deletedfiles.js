import fs from 'node:fs/promises';
import path from 'node:path';

const DELETED_LIST_FILE = 'deleted_files.txt';
const BASE_DIR = path.resolve(process.cwd()); // Ubah jika target folder berbeda

async function cleanupEmptyParentDirs(startDir) {
  let currentDir = startDir;

  while (currentDir.startsWith(BASE_DIR + path.sep)) {
    try {
      const entries = await fs.readdir(currentDir);
      if (entries.length > 0) {
        break;
      }

      await fs.rmdir(currentDir);
      console.log(`[DIR DELETED] ${path.relative(BASE_DIR, currentDir)}`);
      currentDir = path.dirname(currentDir);
    } catch (error) {
      if (error.code === 'ENOENT' || error.code === 'ENOTEMPTY') {
        break;
      }
      throw error;
    }
  }
}

async function deleteFilesFromList() {
  const rawContent = await fs.readFile(DELETED_LIST_FILE, 'utf8');

  const filePaths = rawContent
    .split(/\r?\n/)
    .map((line) => line.trim())
    .filter((line) => line.length > 0 && !line.startsWith('#'));

  if (filePaths.length === 0) {
    console.log('Tidak ada file yang terdaftar untuk dihapus.');
    return;
  }

  for (const relativePath of filePaths) {
    const targetPath = path.resolve(BASE_DIR, relativePath);

    // Cegah penghapusan di luar BASE_DIR
    if (!targetPath.startsWith(BASE_DIR + path.sep)) {
      console.warn(`[SKIP] Path di luar direktori kerja: ${relativePath}`);
      continue;
    }

    try {
      await fs.unlink(targetPath);
      console.log(`[DELETED] ${relativePath}`);
      await cleanupEmptyParentDirs(path.dirname(targetPath));
    } catch (error) {
      if (error.code === 'ENOENT') {
        console.log(`[NOT FOUND] ${relativePath}`);
      } else {
        console.error(`[ERROR] ${relativePath}: ${error.message}`);
      }
    }
  }
}

deleteFilesFromList().catch((err) => {
  console.error('Gagal memproses daftar file:', err);
  process.exitCode = 1;
});
