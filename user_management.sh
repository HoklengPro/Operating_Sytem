#!/bin/bash

# User Management Script
# This script creates users, groups, and directories with proper permissions

echo "===== User Management Script ====="
echo

# Step 1: Create a new group with duplicate checking
while true; do
    read -p "Enter a new group name: " groupname
    
    # Check if group already exists using getent
    if getent group "$groupname" > /dev/null 2>&1; then
        echo "Error: Group '$groupname' already exists. Please try another group name."
    else
        # Create the group
        if sudo groupadd "$groupname" 2>/dev/null; then
            echo "Success: Group '$groupname' created successfully."
            break
        else
            echo "Error: Failed to create group '$groupname'. Please check permissions."
            exit 1
        fi
    fi
done

echo

# Step 2: Create a new user with duplicate checking
while true; do
    read -p "Enter a new username: " username
    
    # Check if user already exists using getent
    if getent passwd "$username" > /dev/null 2>&1; then
        echo "Error: User '$username' already exists. Please try another username."
    else
        # Create the user with bash shell and assign to the group
        if sudo useradd -m -s /bin/bash -g "$groupname" "$username" 2>/dev/null; then
            echo "Success: User '$username' created successfully with Bash login shell."
            break
        else
            echo "Error: Failed to create user '$username'."
            exit 1
        fi
    fi
done

echo

# Step 3: Set password for the user
echo "Setting password for user '$username':"
if sudo passwd "$username"; then
    echo "Success: Password set for user '$username'."
else
    echo "Error: Failed to set password for user '$username'."
    exit 1
fi

echo

# Step 4: Verify user is member of the group (already done by useradd -g)
echo "Verifying user '$username' is member of group '$groupname'..."
if id -nG "$username" | grep -qw "$groupname"; then
    echo "Success: User '$username' is a member of group '$groupname'."
else
    echo "Warning: User '$username' may not be properly assigned to group '$groupname'."
fi

echo

# Step 5: Create a directory at root with same name as user
directory_path="/$username"
echo "Creating directory '$directory_path'..."
if sudo mkdir -p "$directory_path" 2>/dev/null; then
    echo "Success: Directory '$directory_path' created."
else
    echo "Error: Failed to create directory '$directory_path'."
    exit 1
fi

echo

# Step 6: Set ownership to user and group
echo "Setting ownership of '$directory_path' to $username:$groupname..."
if sudo chown "$username":"$groupname" "$directory_path"; then
    echo "Success: Ownership set to $username:$groupname."
else
    echo "Error: Failed to set ownership."
    exit 1
fi

echo

# Step 7: Set permissions - full control for owner and group (770)
echo "Setting permissions to full control for owner and group..."
if sudo chmod 770 "$directory_path"; then
    echo "Success: Permissions set to 770 (rwxrwx---)."
else
    echo "Error: Failed to set permissions."
    exit 1
fi

echo

# Step 8: Set sticky bit to ensure only owner can delete files
echo "Setting sticky bit to ensure only file owner can delete files..."
if sudo chmod +t "$directory_path"; then
    echo "Success: Sticky bit set on '$directory_path'."
else
    echo "Error: Failed to set sticky bit."
    exit 1
fi

echo
echo "===== User Management Complete ====="
echo "Summary:"
echo "  Group created: $groupname"
echo "  User created: $username"
echo "  Directory created: $directory_path"
echo "  Ownership: $username:$groupname"
echo "  Permissions: 1770 (rwxrwx--T)"
echo
