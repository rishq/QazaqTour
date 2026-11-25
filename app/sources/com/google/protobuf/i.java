package com.google.protobuf;

import defpackage.bi4;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public j a(Object obj) {
        d dVar = (d) obj;
        j jVar = dVar.unknownFields;
        if (jVar != j.f) {
            return jVar;
        }
        j jVarC = j.c();
        dVar.unknownFields = jVarC;
        return jVarC;
    }

    public final boolean b(int i, c cVar, Object obj) throws InvalidProtocolBufferException {
        bi4 bi4Var = cVar.a;
        int i2 = cVar.b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            cVar.w(0);
            ((j) obj).d(i3 << 3, Long.valueOf(bi4Var.u()));
            return true;
        }
        if (i4 == 1) {
            cVar.w(1);
            ((j) obj).d((i3 << 3) | 1, Long.valueOf(bi4Var.r()));
            return true;
        }
        if (i4 == 2) {
            ((j) obj).d((i3 << 3) | 2, cVar.e());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            cVar.w(5);
            ((j) obj).d(5 | (i3 << 3), Integer.valueOf(bi4Var.q()));
            return true;
        }
        j jVarC = j.c();
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (cVar.a() != Integer.MAX_VALUE && b(i7, cVar, jVarC)) {
        }
        if (i6 != cVar.b) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
        if (jVarC.e) {
            jVarC.e = false;
        }
        ((j) obj).d(i5 | 3, jVarC);
        return true;
    }
}
