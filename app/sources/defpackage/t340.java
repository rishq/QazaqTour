package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t340 implements Iterator {
    public final /* synthetic */ byte b;
    public int c = 0;
    public final /* synthetic */ j240 d;

    public /* synthetic */ t340(j240 j240Var, byte b) {
        this.b = b;
        this.d = j240Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        j240 j240Var = this.d;
        switch (b) {
            case 0:
                return this.c < j240Var.b.length();
            default:
                return this.c < j240Var.b.length();
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        byte b = this.b;
        j240 j240Var = this.d;
        switch (b) {
            case 0:
                int i = this.c;
                String str = j240Var.b;
                if (i >= str.length()) {
                    ea20.f();
                    return null;
                }
                int i2 = this.c;
                this.c = i2 + 1;
                return new j240(String.valueOf(str.charAt(i2)));
            default:
                if (this.c >= j240Var.b.length()) {
                    ea20.f();
                    return null;
                }
                int i3 = this.c;
                this.c = i3 + 1;
                return new j240(String.valueOf(i3));
        }
    }
}
