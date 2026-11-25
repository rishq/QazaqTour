package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mi4 extends fi4 {
    public final int b;
    public boolean c;
    public int d;

    public mi4(char c, char c2) {
        this.b = c2;
        boolean z = c <= c2;
        this.c = z;
        this.d = z ? c : c2;
    }

    @Override // defpackage.fi4
    public final char a() {
        int i = this.d;
        if (i != this.b) {
            this.d = i + 1;
        } else {
            if (!this.c) {
                ea20.f();
                return (char) 0;
            }
            this.c = false;
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }
}
