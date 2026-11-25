package defpackage;

import android.text.TextUtils;
import androidx.media3.common.ParserException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b230 implements c7c {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final pvy b;
    public final iox d;
    public final boolean e;
    public e7c f;
    public int h;
    public final lop c = new lop();
    public byte[] g = new byte[1024];

    public b230(String str, pvy pvyVar, iox ioxVar, boolean z) {
        this.a = str;
        this.b = pvyVar;
        this.d = ioxVar;
        this.e = z;
    }

    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        String strN;
        this.f.getClass();
        int length = (int) d7cVar.getLength();
        int i2 = this.h;
        byte[] bArrCopyOf = this.g;
        if (i2 == bArrCopyOf.length) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, ((length != -1 ? length : bArrCopyOf.length) * 3) / 2);
            this.g = bArrCopyOf;
        }
        int i3 = this.h;
        int i4 = d7cVar.read(bArrCopyOf, i3, bArrCopyOf.length - i3);
        if (i4 != -1) {
            int i5 = this.h + i4;
            this.h = i5;
            if (length == -1 || i5 != length) {
                return 0;
            }
        }
        lop lopVar = new lop(this.g);
        c230.d(lopVar);
        String strN2 = lopVar.n(StandardCharsets.UTF_8);
        long jX = 0;
        long jC = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(strN2)) {
                while (true) {
                    String strN3 = lopVar.n(StandardCharsets.UTF_8);
                    if (strN3 == null) {
                        break;
                    }
                    if (c230.a.matcher(strN3).matches()) {
                        do {
                            strN = lopVar.n(StandardCharsets.UTF_8);
                            if (strN == null) {
                                break;
                            }
                        } while (!strN.isEmpty());
                    } else {
                        Matcher matcher2 = a230.a.matcher(strN3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    g(0L);
                    return -1;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jC2 = c230.c(strGroup);
                String str = va20.a;
                long jB = this.b.b(va20.X((jX + jC2) - jC, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                jbz jbzVarG = g(jB - jC2);
                byte[] bArr = this.g;
                int i6 = this.h;
                lop lopVar2 = this.c;
                lopVar2.K(i6, bArr);
                jbzVarG.g(this.h, lopVar2);
                jbzVarG.a(jB, 1, this.h, 0, null);
                return -1;
            }
            if (strN2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = i.matcher(strN2);
                if (!matcher3.find()) {
                    throw ParserException.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strN2), null);
                }
                Matcher matcher4 = j.matcher(strN2);
                if (!matcher4.find()) {
                    throw ParserException.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strN2), null);
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jC = c230.c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                long j2 = Long.parseLong(strGroup3);
                String str2 = va20.a;
                jX = va20.X(j2, 1000000L, 90000L, RoundingMode.DOWN);
            }
            strN2 = lopVar.n(StandardCharsets.UTF_8);
        }
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        ym8 ym8Var = (ym8) d7cVar;
        ym8Var.g(this.g, 0, 6, false);
        byte[] bArr = this.g;
        lop lopVar = this.c;
        lopVar.K(6, bArr);
        if (c230.a(lopVar)) {
            return true;
        }
        ym8Var.g(this.g, 6, 3, false);
        lopVar.K(9, this.g);
        return c230.a(lopVar);
    }

    @Override // defpackage.c7c
    public final void c(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        if (this.e) {
            e7cVar = new rc2(e7cVar, this.d);
        }
        this.f = e7cVar;
        e7cVar.m(new yw2(-9223372036854775807L));
    }

    public final jbz g(long j2) {
        jbz jbzVarI = this.f.I(0, 3);
        nud nudVar = new nud();
        nudVar.o = b4l.n("text/vtt");
        nudVar.d = this.a;
        nudVar.t = j2;
        yjx.s(nudVar, jbzVarI);
        this.f.E();
        return jbzVarI;
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
