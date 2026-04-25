#!/usr/bin/python
#Author: Ben Prishtina
#Purpose: Semester Project
#Class: CAP 6135 Malware and Software Vulnerability and Analysis
import requests
import os

def main():
    BASE_URL = "http://masterbehar:8080"
    LIST_URL = f"{BASE_URL}/list?file=uploads"
    DOWNLOAD_URL = f"{BASE_URL}/download"
    
    OUTPUT_DIR = "downloads"
    
    # Create local directory if it doesn't exist
    os.makedirs(OUTPUT_DIR, exist_ok=True)
    
    try:
        # 1. Get file list
        response = requests.get(LIST_URL)
        response.raise_for_status()
    
        data = response.json()
        files = data.get("files", [])
    
        print(f"Found {len(files)} files")
    
        # 2. Download each file
        for filename in files:
            print(f"Downloading: {filename}")
    
            params = {
                "dir": "uploads",
                "file": filename
            }
    
            r = requests.get(DOWNLOAD_URL, params=params, stream=True)
    
            if r.status_code != 200:
                print(f"Failed: {filename} (status {r.status_code})")
                continue
    
            filepath = os.path.join(OUTPUT_DIR, filename)
    
            # 3. Save file (binary safe)
            with open(filepath, "wb") as f:
                for chunk in r.iter_content(chunk_size=8192):
                    if chunk:
                        f.write(chunk)
    
        print("Done.")
    
    except Exception as e:
        print(f"Error: {e}")

if __name__ == "__main__":
    main()
