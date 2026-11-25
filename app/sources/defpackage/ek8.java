package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ek8 {
    public static final /* synthetic */ ek8 a = new ek8();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
    
        if (r2.equals("alltrails") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        if (r2.equals("https") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
    
        if (r2.equals("http") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
    
        r4 = java.net.URI.create(r4);
        r4.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        return new defpackage.gk8(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        if (r2.equals("alltrailsalpha") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        r4 = java.net.URI.create(r4);
        r4.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0062, code lost:
    
        return new defpackage.fk8(r4);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.hk8 a(java.lang.String r4) {
        /*
            r4.getClass()
            r0 = 0
            java.net.URI r1 = java.net.URI.create(r4)     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = r1.getScheme()
            if (r2 != 0) goto Lf
            goto L55
        Lf:
            java.lang.String r3 = r1.getPath()
            if (r3 != 0) goto L16
            goto L55
        L16:
            java.lang.String r1 = r1.getHost()
            if (r1 != 0) goto L1d
            goto L55
        L1d:
            int r1 = r2.hashCode()
            switch(r1) {
                case -1748451824: goto L4d;
                case 3213448: goto L37;
                case 99617003: goto L2e;
                case 510938126: goto L25;
                default: goto L24;
            }
        L24:
            goto L55
        L25:
            java.lang.String r1 = "alltrails"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L56
            goto L55
        L2e:
            java.lang.String r1 = "https"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L55
            goto L40
        L37:
            java.lang.String r1 = "http"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L40
            goto L55
        L40:
            java.net.URI r4 = java.net.URI.create(r4)
            r4.getClass()
            gk8 r0 = new gk8
            r0.<init>(r4)
            return r0
        L4d:
            java.lang.String r1 = "alltrailsalpha"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L56
        L55:
            return r0
        L56:
            java.net.URI r4 = java.net.URI.create(r4)
            r4.getClass()
            fk8 r0 = new fk8
            r0.<init>(r4)
        L62:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek8.a(java.lang.String):hk8");
    }

    public final egh serializer() {
        return ik8.a;
    }
}
