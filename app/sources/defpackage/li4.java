package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class li4 implements Iterable, efh {
    public static final ki4 d = new ki4(null);
    public final char b;
    public final char c;

    public li4(char c, char c2) {
        this.b = c;
        this.c = (char) vbh.M(c, c2, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new mi4(this.b, this.c);
    }
}
