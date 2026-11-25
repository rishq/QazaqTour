package com.google.android.gms.tasks;

import defpackage.w470;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    public static IllegalStateException a(w470 w470Var) {
        String strConcat;
        if (!w470Var.isComplete()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception exception = w470Var.getException();
        if (exception != null) {
            strConcat = "failure";
        } else if (w470Var.isSuccessful()) {
            strConcat = "result ".concat(String.valueOf(w470Var.getResult()));
        } else {
            strConcat = w470Var.d ? "cancellation" : "unknown issue";
        }
        return new DuplicateTaskCompletionException("Complete with: ".concat(strConcat), exception);
    }
}
