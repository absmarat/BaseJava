package com.github.absmarat.webapp.storage;

import com.github.absmarat.webapp.exception.ExistStorageException;
import com.github.absmarat.webapp.exception.NotExistStorageException;
import com.github.absmarat.webapp.model.Resume;

public abstract class AbstractStorage implements Storage {

    @Override
    public final void update(Resume resume) {
        String uuid = resume.getUuid();
        int index = findIndex(uuid);

        if (index < 0) {
            throw new NotExistStorageException(uuid);
        }
        updateResume(resume, index);
    }

    @Override
    public final void save(Resume resume) {
        String uuid = resume.getUuid();
        int index = findIndex(uuid);

        if (index >= 0) {
            throw new ExistStorageException(uuid);
        }
        saveResume(resume, index);
    }

    @Override
    public final Resume get(String uuid) {
        int index = findIndex(uuid);

        if (index < 0) {
            throw new NotExistStorageException(uuid);
        }
        return getResume(index);
    }

    @Override
    public final void delete(String uuid) {
        int index = findIndex(uuid);

        if (index < 0) {
            throw new NotExistStorageException(uuid);
        }
        deleteResume(index);
    }

    protected abstract int findIndex(String uuid);

    protected abstract void saveResume(Resume resume, int index);

    protected abstract void updateResume(Resume resume, int index);

    protected abstract void deleteResume(int index);

    protected abstract Resume getResume(int index);
}
