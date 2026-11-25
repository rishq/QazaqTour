package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q71 {
    public final u71 a;
    public final int b;
    public final long c;
    public final bny d;
    public final CharSequence e;
    public final List f;

    /* JADX WARN: Code duplicated, block: B:104:0x0159  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:138:0x0213  */
    /* JADX WARN: Code duplicated, block: B:139:0x0216  */
    /* JADX WARN: Code duplicated, block: B:141:0x0230  */
    /* JADX WARN: Code duplicated, block: B:143:0x024a  */
    /* JADX WARN: Code duplicated, block: B:145:0x024e A[LOOP:1: B:144:0x024c->B:145:0x024e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x027b  */
    /* JADX WARN: Code duplicated, block: B:149:0x027f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0297  */
    /* JADX WARN: Code duplicated, block: B:153:0x02af  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:160:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:163:0x02da  */
    /* JADX WARN: Code duplicated, block: B:164:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:191:0x0345  */
    /* JADX WARN: Code duplicated, block: B:193:0x035b  */
    /* JADX WARN: Code duplicated, block: B:195:0x036e  */
    /* JADX WARN: Code duplicated, block: B:196:0x037a  */
    /* JADX WARN: Code duplicated, block: B:197:0x038d  */
    /* JADX WARN: Code duplicated, block: B:198:0x0396  */
    /* JADX WARN: Code duplicated, block: B:199:0x039b  */
    /* JADX WARN: Code duplicated, block: B:210:0x033f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x024a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:149:0x027f, please report this as an issue */
    public q71(u71 u71Var, int i, int i2, long j) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TextUtils.TruncateAt truncateAt;
        char c;
        TextUtils.TruncateAt truncateAt2;
        bny bnyVarA;
        int i9;
        q71 q71Var;
        int i10;
        Layout layout;
        Spanned spanned;
        ewv[] ewvVarArr;
        CharSequence charSequence;
        Spanned spanned2;
        ArrayList arrayList;
        int i11;
        List list;
        int spanEnd;
        int lineForOffset;
        boolean z;
        boolean z2;
        boolean z3;
        zis zisVar;
        float fI;
        int iC;
        float fH;
        int iC2;
        bny bnyVar;
        float fD;
        int iB;
        float fG;
        float fB;
        float fD2;
        int i12;
        int i13;
        CharSequence charSequence2 = u71Var.i;
        this.a = u71Var;
        this.b = i;
        this.c = j;
        if (b96.i(j) != 0 || b96.j(j) != 0) {
            hmg.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            hmg.a("maxLines should be greater than 0");
        }
        ioy ioyVar = u71Var.c;
        if (i2 == 2) {
            i3 = 0;
            if (!qoy.a(ioyVar.a.h, roy.g(0)) && !qoy.a(ioyVar.a.h, qoy.c) && (i13 = ioyVar.b.a) != 0 && i13 != 5 && i13 != 4 && charSequence2.length() != 0) {
                Spannable spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : null;
                spannableString = spannableString == null ? new SpannableString(charSequence2) : spannableString;
                if (!mbj.e0(spannableString, fig.class)) {
                    spannableString.setSpan(new fig(), spannableString.length() - 1, spannableString.length() - 1, 33);
                }
                charSequence2 = spannableString;
            }
        } else {
            i3 = 0;
        }
        CharSequence charSequence3 = charSequence2;
        this.e = charSequence3;
        n2p n2pVar = ioyVar.b;
        nvw nvwVar = ioyVar.a;
        int i14 = n2pVar.a;
        int i15 = i14 == 1 ? 3 : i14 == 2 ? 4 : i14 == 3 ? 2 : (i14 != 5 && i14 == 6) ? 1 : i3;
        int i16 = i14 == 4 ? 1 : i3;
        int i17 = n2pVar.h == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : i3;
        int i18 = n2pVar.g;
        int i19 = i18 & 255;
        if (i19 == 1) {
            i4 = i3;
        } else if (i19 == 2) {
            i4 = 1;
        } else if (i19 == 3) {
            i4 = 2;
        } else {
            i4 = i3;
        }
        int i20 = (i18 >> 8) & 255;
        if (i20 == 1) {
            i5 = i3;
        } else if (i20 == 2) {
            i5 = 1;
        } else if (i20 == 3) {
            i5 = 2;
        } else if (i20 == 4) {
            i5 = 3;
        } else {
            i5 = i3;
        }
        int i21 = (i18 >> 16) & 255;
        if (i21 == 1) {
            i7 = i3;
            i6 = 2;
        } else {
            i6 = 2;
            i7 = i21 == 2 ? 1 : i3;
        }
        if (i2 != i6) {
            if (i2 == 5) {
                truncateAt2 = TextUtils.TruncateAt.MIDDLE;
            } else if (i2 == 4) {
                i8 = i17;
                truncateAt = TextUtils.TruncateAt.START;
                c = ' ';
            } else {
                i8 = i17;
                nvwVar = nvwVar;
                truncateAt = null;
                c = ' ';
            }
            bnyVarA = a(i15, i16, truncateAt, i, i8, i4, i5, i7, charSequence3);
            Layout layout2 = bnyVarA.f;
            if (Build.VERSION.SDK_INT < 35 || u71Var.h.getLetterSpacing() == 0.0f || (!(i2 == 4 || i2 == 5) || layout2.getEllipsisCount(0) <= 0)) {
                i9 = 2;
                q71Var = this;
                i10 = i;
            } else {
                int ellipsisStart = layout2.getEllipsisStart(0);
                int ellipsisCount = layout2.getEllipsisCount(0) + ellipsisStart;
                i9 = 2;
                CharSequence[] charSequenceArr = {charSequence3.subSequence(0, ellipsisStart), "…", charSequence3.subSequence(ellipsisCount, charSequence3.length())};
                q71Var = this;
                i10 = i;
                bnyVarA = q71Var.a(i15, i16, truncateAt, i10, i8, i4, i5, i7, TextUtils.concat(charSequenceArr));
            }
            int i22 = bnyVarA.g;
            if (i2 == i9 || bnyVarA.a() <= b96.g(j) || i10 <= 1) {
                q71Var.d = bnyVarA;
            } else {
                int iG = b96.g(j);
                for (int i23 = 0; i23 < i22; i23++) {
                    if (bnyVarA.e(i23) > iG) {
                        i22 = i23;
                        break;
                    }
                }
                if (i22 >= 0 && i22 != q71Var.b) {
                    bnyVarA = q71Var.a(i15, i16, truncateAt, i22 < 1 ? 1 : i22, i8, i4, i5, i7, q71Var.e);
                }
                q71Var.d = bnyVarA;
            }
            nvw nvwVar2 = nvwVar;
            q71Var.a.h.c(nvwVar2.a.r(), (((long) Float.floatToRawIntBits(q71Var.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(q71Var.d())) << c), nvwVar2.a.b());
            layout = bnyVarA.f;
            if (layout.getText() instanceof Spanned) {
                CharSequence text = layout.getText();
                text.getClass();
                spanned = (Spanned) text;
                if (spanned.nextSpanTransition(-1, spanned.length(), ewv.class) != spanned.length()) {
                    CharSequence text2 = layout.getText();
                    text2.getClass();
                    ewvVarArr = (ewv[]) ((Spanned) text2).getSpans(0, layout.getText().length(), ewv.class);
                } else {
                    ewvVarArr = null;
                }
            } else {
                ewvVarArr = null;
            }
            if (ewvVarArr != null) {
                for (ewv ewvVar : ewvVarArr) {
                    ((nqw) ewvVar.d).setValue(new bhw((((long) Float.floatToRawIntBits(q71Var.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(q71Var.d())) << c)));
                }
            }
            charSequence = q71Var.e;
            if (charSequence instanceof Spanned) {
                spanned2 = (Spanned) charSequence;
                Object[] spans = spanned2.getSpans(0, charSequence.length(), sdq.class);
                arrayList = new ArrayList(spans.length);
                for (Object obj : spans) {
                    sdq sdqVar = (sdq) obj;
                    int spanStart = spanned2.getSpanStart(sdqVar);
                    spanEnd = spanned2.getSpanEnd(sdqVar);
                    lineForOffset = q71Var.d.f.getLineForOffset(spanStart);
                    if (lineForOffset >= q71Var.b) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (q71Var.d.f.getEllipsisCount(lineForOffset) > 0 || spanEnd <= q71Var.d.f.getEllipsisStart(lineForOffset) + q71Var.d.f.getLineStart(lineForOffset)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (spanEnd > q71Var.d.f(lineForOffset)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2 && !z3 && !z) {
                        boolean z4 = q71Var.d.f.getParagraphDirection(lineForOffset) == 1;
                        boolean zIsRtlCharAt = q71Var.d.f.isRtlCharAt(spanStart);
                        if (!z4 || zIsRtlCharAt) {
                            if (z4 && zIsRtlCharAt) {
                                fH = q71Var.d.i(spanStart, false);
                                iC2 = sdqVar.c();
                            } else {
                                bny bnyVar2 = q71Var.d;
                                if (zIsRtlCharAt) {
                                    fH = bnyVar2.h(spanStart, false);
                                    iC2 = sdqVar.c();
                                } else {
                                    fI = bnyVar2.i(spanStart, false);
                                    iC = sdqVar.c();
                                }
                            }
                            fI = fH - iC2;
                            bnyVar = q71Var.d;
                            switch (sdqVar.h) {
                                case 0:
                                    fD = bnyVar.d(lineForOffset);
                                    iB = sdqVar.b();
                                    fG = fD - iB;
                                    zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                    break;
                                case 1:
                                    fG = bnyVar.g(lineForOffset);
                                    zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                    break;
                                case 2:
                                    fD = bnyVar.e(lineForOffset);
                                    iB = sdqVar.b();
                                    fG = fD - iB;
                                    zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                    break;
                                case 3:
                                    fG = ((bnyVar.e(lineForOffset) + bnyVar.g(lineForOffset)) - sdqVar.b()) / 2.0f;
                                    zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                    break;
                                case 4:
                                    fB = sdqVar.a().ascent;
                                    fD2 = bnyVar.d(lineForOffset);
                                    fG = fD2 + fB;
                                    zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                    break;
                                case 5:
                                    fD = bnyVar.d(lineForOffset) + sdqVar.a().descent;
                                    iB = sdqVar.b();
                                    fG = fD - iB;
                                    zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                    break;
                                case 6:
                                    Paint.FontMetricsInt fontMetricsIntA = sdqVar.a();
                                    fB = ((fontMetricsIntA.ascent + fontMetricsIntA.descent) - sdqVar.b()) / i9;
                                    fD2 = bnyVar.d(lineForOffset);
                                    fG = fD2 + fB;
                                    zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                    break;
                                default:
                                    k530.f("unexpected verticalAlignment");
                                    throw null;
                            }
                        } else {
                            fI = q71Var.d.h(spanStart, false);
                            iC = sdqVar.c();
                        }
                        fH = iC + fI;
                        bnyVar = q71Var.d;
                        switch (sdqVar.h) {
                            case 0:
                                fD = bnyVar.d(lineForOffset);
                                iB = sdqVar.b();
                                fG = fD - iB;
                                zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                break;
                            case 1:
                                fG = bnyVar.g(lineForOffset);
                                zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                break;
                            case 2:
                                fD = bnyVar.e(lineForOffset);
                                iB = sdqVar.b();
                                fG = fD - iB;
                                zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                break;
                            case 3:
                                fG = ((bnyVar.e(lineForOffset) + bnyVar.g(lineForOffset)) - sdqVar.b()) / 2.0f;
                                zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                break;
                            case 4:
                                fB = sdqVar.a().ascent;
                                fD2 = bnyVar.d(lineForOffset);
                                fG = fD2 + fB;
                                zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                break;
                            case 5:
                                fD = bnyVar.d(lineForOffset) + sdqVar.a().descent;
                                iB = sdqVar.b();
                                fG = fD - iB;
                                zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                break;
                            case 6:
                                Paint.FontMetricsInt fontMetricsIntA2 = sdqVar.a();
                                fB = ((fontMetricsIntA2.ascent + fontMetricsIntA2.descent) - sdqVar.b()) / i9;
                                fD2 = bnyVar.d(lineForOffset);
                                fG = fD2 + fB;
                                zisVar = new zis(fI, fG, fH, sdqVar.b() + fG);
                                break;
                            default:
                                k530.f("unexpected verticalAlignment");
                                throw null;
                        }
                    }
                    arrayList.add(zisVar);
                }
                list = arrayList;
            } else {
                list = y9a.b;
            }
            q71Var.f = list;
        }
        truncateAt2 = TextUtils.TruncateAt.END;
        i8 = i17;
        truncateAt = truncateAt2;
        c = ' ';
        bnyVarA = a(i15, i16, truncateAt, i, i8, i4, i5, i7, charSequence3);
        Layout layout3 = bnyVarA.f;
        if (Build.VERSION.SDK_INT < 35) {
            i9 = 2;
            q71Var = this;
            i10 = i;
        } else {
            i9 = 2;
            q71Var = this;
            i10 = i;
        }
        int i24 = bnyVarA.g;
        if (i2 == i9) {
            q71Var.d = bnyVarA;
        } else {
            q71Var.d = bnyVarA;
        }
        nvw nvwVar3 = nvwVar;
        q71Var.a.h.c(nvwVar3.a.r(), (((long) Float.floatToRawIntBits(q71Var.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(q71Var.d())) << c), nvwVar3.a.b());
        layout = bnyVarA.f;
        if (layout.getText() instanceof Spanned) {
            ewvVarArr = null;
        } else {
            CharSequence text3 = layout.getText();
            text3.getClass();
            spanned = (Spanned) text3;
            if (spanned.nextSpanTransition(-1, spanned.length(), ewv.class) != spanned.length()) {
                CharSequence text4 = layout.getText();
                text4.getClass();
                ewvVarArr = (ewv[]) ((Spanned) text4).getSpans(0, layout.getText().length(), ewv.class);
            } else {
                ewvVarArr = null;
            }
        }
        if (ewvVarArr != null) {
            while (i12 < r2) {
                ((nqw) ewvVar.d).setValue(new bhw((((long) Float.floatToRawIntBits(q71Var.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(q71Var.d())) << c)));
            }
        }
        charSequence = q71Var.e;
        if (charSequence instanceof Spanned) {
            list = y9a.b;
        } else {
            spanned2 = (Spanned) charSequence;
            Object[] spans2 = spanned2.getSpans(0, charSequence.length(), sdq.class);
            arrayList = new ArrayList(spans2.length);
            while (i11 < r4) {
                sdq sdqVar2 = (sdq) obj;
                int spanStart2 = spanned2.getSpanStart(sdqVar2);
                spanEnd = spanned2.getSpanEnd(sdqVar2);
                lineForOffset = q71Var.d.f.getLineForOffset(spanStart2);
                if (lineForOffset >= q71Var.b) {
                    z = true;
                } else {
                    z = false;
                }
                if (q71Var.d.f.getEllipsisCount(lineForOffset) > 0) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (spanEnd > q71Var.d.f(lineForOffset)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zisVar = z2 ? null : null;
                arrayList.add(zisVar);
            }
            list = arrayList;
        }
        q71Var.f = list;
    }

    public final bny a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        kfq kfqVar;
        float fD = d();
        u71 u71Var = this.a;
        u91 u91Var = u71Var.h;
        int i8 = u71Var.m;
        ouh ouhVar = u71Var.j;
        ioy ioyVar = u71Var.c;
        r71 r71Var = s71.a;
        xfq xfqVar = ioyVar.c;
        return new bny(charSequence, fD, u91Var, i, truncateAt, i8, (xfqVar == null || (kfqVar = xfqVar.a) == null) ? false : kfqVar.a, i3, i5, i6, i7, i4, i2, ouhVar);
    }

    public final float b() {
        return this.d.a();
    }

    public final long c(zis zisVar, int i, gww gwwVar) {
        int[] iArrG;
        RectF rectFC0 = o41.c0(zisVar);
        int i2 = (!z7j.D(i, 0) && z7j.D(i, 1)) ? 1 : 0;
        r0 r0Var = new r0(gwwVar, (byte) 5);
        int i3 = Build.VERSION.SDK_INT;
        bny bnyVar = this.d;
        if (i3 >= 34) {
            bnyVar.getClass();
            iArrG = n7.h(bnyVar, rectFC0, i2, r0Var);
        } else {
            iArrG = e9j.G(bnyVar, bnyVar.f, bnyVar.c(), rectFC0, i2, r0Var);
        }
        return iArrG == null ? tny.b : uny.a(iArrG[0], iArrG[1]);
    }

    public final float d() {
        return b96.h(this.c);
    }

    public final void e(k74 k74Var) {
        Canvas canvasB = e31.b(k74Var);
        bny bnyVar = this.d;
        if (bnyVar.d) {
            canvasB.save();
            canvasB.clipRect(0.0f, 0.0f, d(), b());
        }
        int i = bnyVar.h;
        if (canvasB.getClipBounds(bnyVar.o)) {
            if (i != 0) {
                canvasB.translate(0.0f, i);
            }
            ThreadLocal threadLocalG = gny.g();
            Object zhyVar = threadLocalG.get();
            if (zhyVar == null) {
                zhyVar = new zhy();
                threadLocalG.set(zhyVar);
            }
            zhy zhyVar2 = (zhy) zhyVar;
            zhyVar2.a = canvasB;
            try {
                bnyVar.f.draw(zhyVar2);
                zhyVar2.a = null;
                if (i != 0) {
                    canvasB.translate(0.0f, (-1.0f) * i);
                }
            } catch (Throwable th) {
                zhyVar2.a = null;
                throw th;
            }
        }
        if (bnyVar.d) {
            canvasB.restore();
        }
    }

    public final void f(k74 k74Var, long j, fwv fwvVar, ujy ujyVar, vbh vbhVar) {
        u91 u91Var = this.a.h;
        byte b = u91Var.c;
        u91Var.d(j);
        u91Var.f(fwvVar);
        u91Var.g(ujyVar);
        u91Var.e(vbhVar);
        u91Var.b(3);
        e(k74Var);
        u91Var.b(b);
    }

    public final void g(k74 k74Var, yl3 yl3Var, float f, fwv fwvVar, ujy ujyVar, vbh vbhVar) {
        u91 u91Var = this.a.h;
        byte b = u91Var.c;
        float fD = d();
        u91Var.c(yl3Var, (((long) Float.floatToRawIntBits(b())) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32), f);
        u91Var.f(fwvVar);
        u91Var.g(ujyVar);
        u91Var.e(vbhVar);
        u91Var.b(3);
        e(k74Var);
        u91Var.b(b);
    }
}
