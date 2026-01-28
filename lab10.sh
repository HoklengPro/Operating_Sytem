#!/bin/bash
# Lab 10 - Archiving Files and Scheduling Tasks
# Complete Solution Script

echo "======================================"
echo "LAB 10 - ARCHIVING AND SCHEDULING"
echo "======================================"
echo ""

# Setup
echo "Step 1: Creating directories..."
cd ~
mkdir -p mybackups archive backup backup_folder sample_logs test_data
echo "✓ Directories created"
echo ""

# Create test data
echo "Step 2: Creating test files..."
cd ~/test_data
echo "Hello from file1" > file1.txt
echo "Hello from file2" > file2.txt
echo "Hello from file3" > file3.txt
echo "✓ Test files created"
echo ""

# TAR Archiving
echo "Step 3: Creating TAR archive..."
cd ~
tar -cvf mybackups/test_data.tar test_data/
echo "✓ TAR archive created"
echo ""

echo "Step 4: Listing TAR contents..."
tar -tvf mybackups/test_data.tar
echo ""

# TAR with GZIP
echo "Step 5: Creating compressed TAR.GZ archive..."
tar -zcvf mybackups/test_data.tar.gz test_data/
echo "✓ Compressed archive created"
echo ""

echo "Step 6: Size comparison..."
ls -lh mybackups/test_data.tar*
echo ""

# Extract TAR
echo "Step 7: Extracting archive..."
cd mybackups
tar -xvf test_data.tar.gz
echo "✓ Archive extracted"
echo ""

# Create sample words file for compression tests
echo "Step 8: Creating sample file for compression tests..."
cd ~/mybackups
cat /dev/urandom | base64 | head -c 1000000 > words 2>/dev/null
echo "✓ Sample file created (1MB)"
echo ""

# GZIP compression
echo "Step 9: Testing GZIP compression..."
cp words words_gzip
ls -lh words_gzip
gzip words_gzip
ls -lh words_gzip.gz
echo "✓ GZIP compression complete"
echo ""

# BZIP2 compression
echo "Step 10: Testing BZIP2 compression..."
cp words words_bzip2
ls -lh words_bzip2
bzip2 words_bzip2
ls -lh words_bzip2.bz2
echo "✓ BZIP2 compression complete"
echo ""

# XZ compression
echo "Step 11: Testing XZ compression..."
cp words words_xz
ls -lh words_xz
xz words_xz
ls -lh words_xz.xz
echo "✓ XZ compression complete"
echo ""

# Compression comparison
echo "Step 12: Compression comparison..."
echo "Original size: $(du -h words | cut -f1)"
echo "GZIP size:     $(du -h words_gzip.gz | cut -f1)"
echo "BZIP2 size:    $(du -h words_bzip2.bz2 | cut -f1)"
echo "XZ size:       $(du -h words_xz.xz | cut -f1)"
echo ""

# ZIP compression
echo "Step 13: Testing ZIP compression..."
cd ~/mybackups
zip words.zip words
echo "✓ ZIP compression complete"
echo ""

echo "Step 14: Creating recursive ZIP..."
zip -r test_data.zip test_data/
echo "✓ Recursive ZIP complete"
echo ""

echo "Step 15: Listing ZIP contents..."
unzip -l test_data.zip
echo ""

# CASE SCENARIO - Log Archive
echo "======================================"
echo "CASE SCENARIO: LOG FILE ARCHIVE"
echo "======================================"
echo ""

echo "Step 16: Creating sample log files..."
cd ~/sample_logs
echo "Sample alternatives log" > alternatives.log
echo "Sample auth log" > auth.log
echo "Sample bootstrap log" > bootstrap.log
echo "Sample cron log" > cron.log
echo "Sample dpkg log" > dpkg.log
echo "Sample kern log" > kern.log
echo "Sample mail log" > mail.log
echo "✓ Sample log files created"
echo ""

echo "Step 17: Creating log archive (no path names)..."
cd ~/sample_logs
tar -cvf ~/archive/log.tar *.log
echo "✓ Log archive created in ~/archive/log.tar"
echo ""

echo "Step 18: Listing archive contents..."
tar -tvf ~/archive/log.tar
echo ""

echo "Step 19: Extracting to ~/backup/..."
cd ~/backup
tar -xvf ~/archive/log.tar
echo "✓ Files extracted"
echo ""

echo "Step 20: Verifying extraction..."
ls ~/backup/
echo ""

# Summary
echo "======================================"
echo "LAB COMPLETION SUMMARY"
echo "======================================"
echo ""
echo "✓ TAR archiving completed"
echo "✓ GZIP compression completed"
echo "✓ BZIP2 compression completed"
echo "✓ XZ compression completed"
echo "✓ ZIP/UNZIP completed"
echo "✓ Case Scenario completed"
echo ""
echo "Files created:"
echo "  ~/archive/log.tar"
echo "  ~/backup/*.log (7 files)"
echo "  ~/mybackups/*.tar*"
echo "  ~/mybackups/*.zip"
echo ""
echo "======================================"
echo "CRON SCHEDULING EXERCISES"
echo "======================================"
echo ""
echo "To add cron jobs, run: crontab -e"
echo ""
echo "Exercise 1: Date every Friday at 1:00 PM"
echo "0 13 * * 5 date >> ~/friday_date.log 2>&1"
echo ""
echo "Exercise 2: Date every minute"
echo "* * * * * /bin/bash -c 'date' >> ~/output.log 2>&1"
echo ""
echo "Exercise 3: Backup every Monday at midnight"
echo "0 0 * * 1 tar -czf ~/backup_folder_\$(date +\\%Y\\%m\\%d_\\%H\\%M\\%S).tar.gz ~/backup_folder/"
echo ""
echo "======================================"
echo "LAB 10 COMPLETE! 🎉"
echo "======================================"
