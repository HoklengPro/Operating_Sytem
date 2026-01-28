#!/bin/bash

# Download Manager Script
# Automatically organizes files by extension into category folders

echo "===== Download Manager Script ====="
echo "Organizing files in current directory by file type..."
echo

# Counter for organized files
organized_count=0
skipped_count=0

# Loop through all files in current directory (not directories or hidden files)
for file in *; do
    # Skip if it's a directory
    if [ -d "$file" ]; then
        continue
    fi
    
    # Skip the script itself
    if [ "$file" = "$(basename "$0")" ]; then
        continue
    fi
    
    # Skip hidden files
    if [[ "$file" == .* ]]; then
        continue
    fi
    
    # Get the file extension (everything after the last dot)
    if [[ "$file" == *.* ]]; then
        extension="${file##*.}"
        # Convert extension to lowercase for consistency
        extension=$(echo "$extension" | tr '[:upper:]' '[:lower:]')
    else
        # Files without extension go to "no_extension" folder
        extension="no_extension"
    fi
    
    # Create folder for this extension if it doesn't exist
    if [ ! -d "$extension" ]; then
        mkdir -p "$extension"
        echo "Created folder: $extension/"
    fi
    
    # Move file to the appropriate folder
    if mv "$file" "$extension/"; then
        echo "Moved: $file -> $extension/"
        ((organized_count++))
    else
        echo "Warning: Failed to move $file"
        ((skipped_count++))
    fi
done

echo
echo "===== Organization Complete ====="
echo "Files organized: $organized_count"
echo "Files skipped: $skipped_count"
echo

# Display summary of created folders
if [ $organized_count -gt 0 ]; then
    echo "Created/Used folders:"
    for dir in */; do
        if [ -d "$dir" ]; then
            file_count=$(find "$dir" -maxdepth 1 -type f | wc -l)
            echo "  $dir ($file_count files)"
        fi
    done
fi

echo
