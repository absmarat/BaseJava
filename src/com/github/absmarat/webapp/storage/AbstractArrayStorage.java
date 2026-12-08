package com.github.absmarat.webapp.storage;

import com.github.absmarat.webapp.exception.StorageException;
import com.github.absmarat.webapp.model.Resume;

import java.util.Arrays;

public abstract class AbstractArrayStorage extends AbstractStorage {
    public static final int STORAGE_LIMIT = 10000;

    protected Resume[] storage = new Resume[STORAGE_LIMIT];
    protected int size = 0;

    @Override
    protected void updateResume(Resume resume, Object searchKey) {
        storage[(Integer)searchKey] = resume;
    }

    @Override
    protected void saveResume(Resume resume, Object searchKey) {
        if (size >= STORAGE_LIMIT) {
            throw new StorageException("Storage overflow", resume.getUuid());
        }
        saveElement(resume, (Integer)searchKey);
        size++;
    }

    @Override
    protected void deleteResume(Object searchKey) {
        deleteElement((Integer)searchKey);
        storage[size - 1] = null;
        size--;
    }

    @Override
    protected boolean isExist(Object searchKey) {
        return (Integer)searchKey >= 0;
    }

    @Override
    protected Resume getResume(Object searchKey) {
        return storage[(Integer)searchKey];
    }

    @Override
    public void clear() {
        Arrays.fill(storage, 0, size, null);
        size = 0;
    }

    /**
     * @return array, contains only Resumes in storage (without null)
     */
    @Override
    public Resume[] getAll() {
        return Arrays.copyOf(storage, size);
    }

    @Override
    public int size() {
        return size;
    }

    protected abstract void saveElement(Resume resume, int index);

    protected abstract void deleteElement(int index);
}
