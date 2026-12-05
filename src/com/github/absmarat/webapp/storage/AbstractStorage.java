package com.github.absmarat.webapp.storage;

import com.github.absmarat.webapp.exception.ExistStorageException;
import com.github.absmarat.webapp.exception.NotExistStorageException;
import com.github.absmarat.webapp.model.Resume;

public abstract class AbstractStorage implements Storage {

    @Override
    public final void update(Resume resume) {
        updateResume(resume, receiveExistIndex(resume.getUuid()));
    }

    @Override
    public final void save(Resume resume) {
        saveResume(resume, receiveNotExistIndex(resume.getUuid()));
    }

    @Override
    public final Resume get(String uuid) {
        return getResume(receiveExistIndex(uuid));
    }

    @Override
    public final void delete(String uuid) {
        deleteResume(receiveExistIndex(uuid));
    }

    private int receiveNotExistIndex(String uuid) {
        int index = findIndex(uuid);

        if (index >= 0) throw new ExistStorageException(uuid);
        return index;
    }

    private int receiveExistIndex(String uuid) {
        int index = findIndex(uuid);

        if (index < 0) throw new NotExistStorageException(uuid);
        return index;
    }

    protected abstract int findIndex(String uuid);

    protected abstract void saveResume(Resume resume, int index);

    protected abstract void updateResume(Resume resume, int index);

    protected abstract void deleteResume(int index);

    protected abstract Resume getResume(int index);
}
