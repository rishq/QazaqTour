package defpackage;

import ch.qos.logback.core.util.FileSize;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class rax {
    public static final rax BYTES;
    public static final rax GIGABYTES;
    public static final rax KILOBYTES;
    public static final rax MEGABYTES;
    public static final rax TERABYTES;
    public static final /* synthetic */ rax[] c;
    public final long b;

    static {
        max maxVar = new max("TERABYTES", 0, 1099511627776L);
        TERABYTES = maxVar;
        nax naxVar = new nax("GIGABYTES", 1, FileSize.GB_COEFFICIENT);
        GIGABYTES = naxVar;
        oax oaxVar = new oax("MEGABYTES", 2, FileSize.MB_COEFFICIENT);
        MEGABYTES = oaxVar;
        pax paxVar = new pax("KILOBYTES", 3, FileSize.KB_COEFFICIENT);
        KILOBYTES = paxVar;
        qax qaxVar = new qax("BYTES", 4, 1L);
        BYTES = qaxVar;
        c = new rax[]{maxVar, naxVar, oaxVar, paxVar, qaxVar};
    }

    public rax(String str, int i, long j) {
        super(str, i);
        this.b = j;
    }

    public static rax valueOf(String str) {
        return (rax) Enum.valueOf(rax.class, str);
    }

    public static rax[] values() {
        return (rax[]) c.clone();
    }

    public abstract long convert(long j, rax raxVar);

    public long toBytes(long j) {
        return j * this.b;
    }

    public long toGigabytes(long j) {
        return (j * this.b) / GIGABYTES.b;
    }

    public long toKilobytes(long j) {
        return (j * this.b) / KILOBYTES.b;
    }

    public long toMegabytes(long j) {
        return (j * this.b) / MEGABYTES.b;
    }

    public long toTerabytes(long j) {
        return (j * this.b) / TERABYTES.b;
    }
}
