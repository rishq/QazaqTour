package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cnw extends y4 {
    public static final /* synthetic */ int d = 0;
    public Object b;
    public int c;

    public static final cnw f() {
        return new cnw();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Object obj2;
        int i = this.c;
        if (i == 0) {
            this.b = obj;
        } else {
            Object obj3 = this.b;
            if (i == 1) {
                if (Intrinsics.f(obj3, obj)) {
                    return false;
                }
                this.b = new Object[]{this.b, obj};
            } else if (i < 5) {
                obj3.getClass();
                Object[] objArr = (Object[]) obj3;
                if (w52.t(obj, objArr)) {
                    return false;
                }
                int i2 = this.c;
                if (i2 == 4) {
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    LinkedHashSet linkedHashSet = new LinkedHashSet(rjk.a(objArrCopyOf.length));
                    w52.S(objArrCopyOf, linkedHashSet);
                    linkedHashSet.add(obj);
                    obj2 = linkedHashSet;
                } else {
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i2 + 1);
                    objArrCopyOf2[objArrCopyOf2.length - 1] = obj;
                    obj2 = objArrCopyOf2;
                }
                this.b = obj2;
            } else {
                obj3.getClass();
                if (!p310.d(obj3).add(obj)) {
                    return false;
                }
            }
        }
        this.c++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.b = null;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (d() == 0) {
            return false;
        }
        if (d() == 1) {
            return Intrinsics.f(this.b, obj);
        }
        int iD = d();
        Object obj2 = this.b;
        if (iD < 5) {
            obj2.getClass();
            return w52.t(obj, (Object[]) obj2);
        }
        obj2.getClass();
        return ((Set) obj2).contains(obj);
    }

    @Override // defpackage.y4
    public final int d() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.c;
        if (i == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        Object obj = this.b;
        if (i == 1) {
            return new ulv(obj, (byte) 1);
        }
        if (i < 5) {
            obj.getClass();
            return new kz4((Object[]) obj);
        }
        obj.getClass();
        return p310.d(obj).iterator();
    }
}
