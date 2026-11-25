package com.mapbox.bindgen;

import defpackage.fbu;
import defpackage.wg3;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
class ObjectReferences {
    private Object mainReference;
    private ArrayList<Object> additionalReferences = null;
    private int referenceCount = 1;

    public ObjectReferences(Object obj) {
        this.mainReference = obj;
    }

    private void deleteAdditionalReference(int i) {
        int i2 = i - 1;
        ArrayList<Object> arrayList = this.additionalReferences;
        if (arrayList == null || i2 >= arrayList.size()) {
            wg3.m(fbu.f(i2, "Attempted to delete an invalid reference index: "));
        } else if (this.additionalReferences.get(i2) != null) {
            this.referenceCount--;
            this.additionalReferences.set(i2, null);
        }
    }

    private void deleteMainReference() {
        if (this.mainReference != null) {
            this.referenceCount--;
            this.mainReference = null;
        }
    }

    public int addAdditional(Object obj) {
        this.referenceCount++;
        ArrayList<Object> arrayList = this.additionalReferences;
        if (arrayList == null) {
            arrayList = new ArrayList<>(3);
            this.additionalReferences = arrayList;
        }
        arrayList.add(obj);
        return this.additionalReferences.size();
    }

    public void delete(int i) {
        if (i == 0) {
            deleteMainReference();
        } else if (i > 0) {
            deleteAdditionalReference(i);
        }
    }

    public Object get(int i) {
        if (i == 0) {
            return this.mainReference;
        }
        if (i < 0) {
            return null;
        }
        int i2 = i - 1;
        ArrayList<Object> arrayList = this.additionalReferences;
        if (arrayList != null && i2 < arrayList.size()) {
            return this.additionalReferences.get(i2);
        }
        wg3.m(fbu.f(i2, "Attempted to access an invalid reference index: "));
        return null;
    }

    public int getReferenceCount() {
        return this.referenceCount;
    }
}
