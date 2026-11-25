package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class an5 {
    public boolean a;
    public int b;
    public Object c;

    public an5() {
        this.c = new Object[4];
        this.b = 0;
    }

    public boolean a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public vcw c() {
        return (vcw) this.c;
    }

    public void d(Object obj) {
        int i;
        obj.getClass();
        int length = ((Object[]) this.c).length;
        int i2 = this.b;
        int i3 = i2 + 1;
        if (i3 < 0) {
            k530.l("cannot store more than Integer.MAX_VALUE elements");
            return;
        }
        if (i3 <= length) {
            i = length;
        } else {
            i = (length >> 1) + length + 1;
            if (i < i3) {
                int iHighestOneBit = Integer.highestOneBit(i2);
                i = iHighestOneBit + iHighestOneBit;
            }
            if (i < 0) {
                i = Integer.MAX_VALUE;
            }
        }
        if (i > length || this.a) {
            this.c = Arrays.copyOf((Object[]) this.c, i);
            this.a = false;
        }
        Object[] objArr = (Object[]) this.c;
        int i4 = this.b;
        this.b = i4 + 1;
        objArr[i4] = obj;
    }

    public fx30 e() {
        this.a = true;
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        gt30 gt30Var = yv30.c;
        return i == 0 ? fx30.f : new fx30(i, objArr);
    }

    public an5(vcw vcwVar, int i, boolean z) {
        this.c = vcwVar;
        this.b = i;
        this.a = z;
    }
}
