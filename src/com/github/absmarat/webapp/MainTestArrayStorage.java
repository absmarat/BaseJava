package com.github.absmarat.webapp;

import com.github.absmarat.webapp.model.Resume;
import com.github.absmarat.webapp.storage.ListStorage;
import com.github.absmarat.webapp.storage.MapStorage;
import com.github.absmarat.webapp.storage.Storage;

/**
 * Test for your com.github.absmarat.webapp.storage.ArrayStorage implementation
 */
public class MainTestArrayStorage {
    //static final Storage ARRAY_STORAGE = new ArrayStorage();
    //static final Storage ARRAY_STORAGE = new SortedArrayStorage();
    //static final Storage ARRAY_STORAGE = new ListStorage();
    static final Storage MAP_STORAGE = new MapStorage();


    public static void main(String[] args) {
        Resume resume1 = new Resume("uuid1");
        Resume resume2 = new Resume("uuid2");
        Resume resume3 = new Resume("uuid3");

        MAP_STORAGE.save(resume1);
        MAP_STORAGE.save(resume2);
        MAP_STORAGE.save(resume3);

        System.out.println("Get resume1: " + MAP_STORAGE.get(resume1.getUuid()));
        System.out.println("Size: " + MAP_STORAGE.size());

        //System.out.println("Get dummy: " + ARRAY_STORAGE.get("dummy"));

        MAP_STORAGE.update(resume3);
        printAll();
        MAP_STORAGE.delete(resume1.getUuid());
        printAll();
        MAP_STORAGE.clear();
        printAll();

        System.out.println("Size: " + MAP_STORAGE.size());
    }

    static void printAll() {
        System.out.println("\nGet All");
        for (Resume r : MAP_STORAGE.getAll()) {
            System.out.println(r);
        }
    }
}
