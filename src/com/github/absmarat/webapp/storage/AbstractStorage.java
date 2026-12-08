package com.github.absmarat.webapp.storage;

import com.github.absmarat.webapp.exception.ExistStorageException;
import com.github.absmarat.webapp.exception.NotExistStorageException;
import com.github.absmarat.webapp.model.Resume;

public abstract class AbstractStorage implements Storage {

    @Override
    public final void update(Resume resume) {
        updateResume(resume, receiveExistedSearchKey(resume.getUuid()));
    }

    @Override
    public final void save(Resume resume) {
        saveResume(resume, receiveNotExistedSearchKey(resume.getUuid()));
    }

    @Override
    public final Resume get(String uuid) {
        return getResume(receiveExistedSearchKey(uuid));
    }

    @Override
    public final void delete(String uuid) {
        deleteResume(receiveExistedSearchKey(uuid));
    }

    private Object receiveNotExistedSearchKey(String uuid) {
        Object searchKey = receiveSearchKey(uuid);

        if (isExist(searchKey)) {
            throw new ExistStorageException(uuid);
        }
        return searchKey;
    }

    private Object receiveExistedSearchKey(String uuid) {
        Object searchKey = receiveSearchKey(uuid);

        if (!isExist(searchKey)) {
            throw new NotExistStorageException(uuid);
        }
        return searchKey;
    }

    protected abstract Object receiveSearchKey(String uuid);

    protected abstract void saveResume(Resume resume, Object searchKey);

    protected abstract void updateResume(Resume resume, Object searchKey);

    protected abstract void deleteResume(Object searchKey);

    protected abstract Resume getResume(Object searchKey);

    protected abstract boolean isExist(Object searchKey);
}
