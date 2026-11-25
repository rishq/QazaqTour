package com.qazaqtour.model.rpc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ErrorCollection {
    private final List<Error> errors = new ArrayList();

    public void addError(Error error) {
        this.errors.add(error);
    }

    public List<Error> getErrors() {
        return Collections.unmodifiableList(this.errors);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ErrorCollection [errors=");
        Iterator<Error> it = this.errors.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
