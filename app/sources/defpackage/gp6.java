package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gp6 implements Comparator {
    public static final gp6 c = new gp6(0);
    public static final gp6 d = new gp6(1);
    public static final gp6 e = new gp6(2);
    public static final gp6 f = new gp6(3);
    public static final gp6 g = new gp6(4);
    public static final gp6 h = new gp6(5);
    public final /* synthetic */ byte b;

    public /* synthetic */ gp6(byte b) {
        this.b = b;
    }

    public static int a(eh8 eh8Var) {
        if (eh8Var == null) {
            w69.a(36);
            throw null;
        }
        int i = w69.a;
        if (w69.m(eh8Var, ln4.ENUM_ENTRY)) {
            return 8;
        }
        if (eh8Var instanceof n96) {
            return 7;
        }
        if (eh8Var instanceof ekr) {
            return ((ekr) eh8Var).E() == null ? 6 : 5;
        }
        if (eh8Var instanceof q4e) {
            return ((q4e) eh8Var).E() == null ? 4 : 3;
        }
        if (eh8Var instanceof x9l) {
            return 2;
        }
        return eh8Var instanceof b89 ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0199  */
    /* JADX WARN: Code duplicated, block: B:109:0x019d  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:307:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:318:0x060e  */
    /* JADX WARN: Code duplicated, block: B:328:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:78:0x011c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0120  */
    /* JADX WARN: Code duplicated, block: B:82:0x0126  */
    /* JADX WARN: Code duplicated, block: B:83:0x012b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0147  */
    /* JADX WARN: Code duplicated, block: B:91:0x014b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0170  */
    /* JADX WARN: Code duplicated, block: B:99:0x0174  */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0616, code lost:
    
        if (r8 == false) goto L324;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compare(java.lang.Object r8, java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 1638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gp6.compare(java.lang.Object, java.lang.Object):int");
    }
}
