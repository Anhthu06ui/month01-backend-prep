#!/data/data/com.termux/files/usr/bin/bash

SOURCE_DIR="$HOME/hoc_code/month01/java_oop"
BACKUP_DIR="$HOME/backups"
DATE=$(date +"%Y-%m-%d_%H-%M-%S")
ARCHIVE_NAME="java_oop_backup_$DATE.tar.gz"

mkdir -p "$BACKUP_DIR"

if [ -d "$SOURCE_DIR" ]; then
    tar -czf "$BACKUP_DIR/$ARCHIVE_NAME" -C "$SOURCE_DIR" .
    echo "[OK] Backup thanh cong: $BACKUP_DIR/$ARCHIVE_NAME"
    ls -lh "$BACKUP_DIR/$ARCHIVE_NAME"
else
    echo "[ERROR] Khong tim thay thu muc nguon: $SOURCE_DIR"
    exit 1
fi
