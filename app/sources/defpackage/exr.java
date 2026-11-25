package defpackage;

import java.util.Random;
import java.util.function.Supplier;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class exr implements v9g {
    public static final exr INSTANCE;
    public static final Supplier b;
    public static final /* synthetic */ exr[] c;

    static {
        exr exrVar = new exr("INSTANCE", 0);
        INSTANCE = exrVar;
        c = new exr[]{exrVar};
        b = zfj.Q();
    }

    public static exr valueOf(String str) {
        return (exr) Enum.valueOf(exr.class, str);
    }

    public static exr[] values() {
        return (exr[]) c.clone();
    }

    @Override // defpackage.v9g
    public String generateSpanId() {
        long jNextLong;
        Random random = (Random) b.get();
        do {
            jNextLong = random.nextLong();
        } while (jNextLong == 0);
        if (jNextLong == 0) {
            return "0000000000000000";
        }
        ThreadLocal threadLocal = dgy.a;
        char[] cArr = (char[]) threadLocal.get();
        if (cArr == null || cArr.length < 16) {
            cArr = new char[16];
            threadLocal.set(cArr);
        }
        tbo.b(jNextLong, cArr, 0);
        return new String(cArr, 0, 16);
    }

    @Override // defpackage.v9g
    public String generateTraceId() {
        long jNextLong;
        Random random = (Random) b.get();
        long jNextLong2 = random.nextLong();
        do {
            jNextLong = random.nextLong();
        } while (jNextLong == 0);
        if (jNextLong2 == 0 && jNextLong == 0) {
            return "00000000000000000000000000000000";
        }
        ThreadLocal threadLocal = dgy.a;
        char[] cArr = (char[]) threadLocal.get();
        if (cArr == null || cArr.length < 32) {
            cArr = new char[32];
            threadLocal.set(cArr);
        }
        tbo.b(jNextLong2, cArr, 0);
        tbo.b(jNextLong, cArr, 16);
        return new String(cArr, 0, 32);
    }

    @Override // defpackage.v9g
    public boolean generatesRandomTraceIds() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "RandomIdGenerator{}";
    }
}
