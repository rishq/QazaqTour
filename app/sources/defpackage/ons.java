package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ons extends tns implements b7h {
    public final Constructor a;

    public ons(Constructor constructor) {
        this.a = constructor;
    }

    @Override // defpackage.tns
    public final Member c() {
        return this.a;
    }

    @Override // defpackage.b7h
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.a.getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new zns(typeVariable));
        }
        return arrayList;
    }

    public final Constructor j() {
        return this.a;
    }
}
