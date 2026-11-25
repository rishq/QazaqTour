package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pd20 extends rd20 implements Iterable, efh {
    public final String b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final List j;
    public final ArrayList k;

    public pd20(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.b = str;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
        this.i = f7;
        this.j = list;
        this.k = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof pd20)) {
            return false;
        }
        pd20 pd20Var = (pd20) obj;
        return Intrinsics.f(this.b, pd20Var.b) && this.c == pd20Var.c && this.d == pd20Var.d && this.e == pd20Var.e && this.f == pd20Var.f && this.g == pd20Var.g && this.h == pd20Var.h && this.i == pd20Var.i && Intrinsics.f(this.j, pd20Var.j) && this.k.equals(pd20Var.k);
    }

    public final int hashCode() {
        return this.k.hashCode() + fbu.b(h18.b(h18.b(h18.b(h18.b(h18.b(h18.b(h18.b(this.b.hashCode() * 31, this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), this.i, 31), 31, this.j);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new y3(this);
    }
}
