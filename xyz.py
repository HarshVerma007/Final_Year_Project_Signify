import tensorflow as tf
import h5py

# Open the file using h5py to check if it's valid
try:
    with h5py.File('model.h5', 'r') as file:
        print("File loaded successfully!")
except Exception as e:
    print("Error loading file:", e)
