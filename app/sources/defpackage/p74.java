package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.BidiFormatter;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import ch.qos.logback.classic.Level;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p74 extends View implements nox {
    public final ArrayList b;
    public List c;
    public float d;
    public v74 e;
    public float f;

    public p74(Context context, int i) {
        super(context, null);
        this.b = new ArrayList();
        this.c = Collections.EMPTY_LIST;
        this.d = 0.0533f;
        this.e = v74.g;
        this.f = 0.08f;
    }

    @Override // defpackage.nox
    public final void a(List list, v74 v74Var, float f, float f2) {
        this.c = list;
        this.e = v74Var;
        this.d = f;
        this.f = f2;
        while (true) {
            ArrayList arrayList = this.b;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new hox(getContext()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:258:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:260:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:262:0x05fe  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v21, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v19, types: [zxm] */
    /* JADX WARN: Type inference failed for: r7v6, types: [zxm] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        Object[] objArr;
        int[] iArr;
        Spanned spanned;
        int[] iArr2;
        List listS;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        float f2;
        int i7;
        float f3;
        int i8;
        int iMax;
        int iMin;
        int iRound;
        int i9;
        p74 p74Var = this;
        Canvas canvas2 = canvas;
        List list = p74Var.c;
        if (list.isEmpty()) {
            return;
        }
        int height = p74Var.getHeight();
        int paddingLeft = p74Var.getPaddingLeft();
        int paddingTop = p74Var.getPaddingTop();
        int width = p74Var.getWidth() - p74Var.getPaddingRight();
        int paddingBottom = height - p74Var.getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i10 = paddingBottom - paddingTop;
        float fW = szi.W(0, height, i10, p74Var.d);
        float f4 = 0.0f;
        if (fW <= 0.0f) {
            return;
        }
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            yz6 yz6VarA = (yz6) list.get(i11);
            float f5 = f4;
            if (yz6VarA.p != Integer.MIN_VALUE) {
                wz6 wz6VarA = yz6VarA.a();
                wz6VarA.h = -3.4028235E38f;
                wz6VarA.i = Level.ALL_INT;
                wz6VarA.c = null;
                int i12 = yz6VarA.f;
                float f6 = yz6VarA.e;
                if (i12 == 0) {
                    wz6VarA.e = 1.0f - f6;
                    i9 = 0;
                    wz6VarA.f = 0;
                } else {
                    i9 = 0;
                    wz6VarA.e = (-f6) - 1.0f;
                    wz6VarA.f = 1;
                }
                int i13 = yz6VarA.g;
                if (i13 == 0) {
                    wz6VarA.g = 2;
                } else if (i13 == 2) {
                    wz6VarA.g = i9;
                }
                yz6VarA = wz6VarA.a();
            }
            float fW2 = szi.W(yz6VarA.n, height, i10, yz6VarA.o);
            hox hoxVar = (hox) p74Var.b.get(i11);
            v74 v74Var = p74Var.e;
            List list2 = list;
            float f7 = p74Var.f;
            TextPaint textPaint = hoxVar.f;
            int i14 = height;
            Bitmap bitmap = yz6VarA.d;
            int i15 = i10;
            float f8 = yz6VarA.k;
            int i16 = size;
            float f9 = yz6VarA.j;
            int i17 = i11;
            int i18 = yz6VarA.i;
            float f10 = yz6VarA.h;
            int i19 = yz6VarA.g;
            float f11 = fW;
            int i20 = yz6VarA.f;
            float f12 = yz6VarA.e;
            Layout.Alignment alignment = yz6VarA.b;
            ?? spannableStringBuilder = yz6VarA.a;
            boolean z2 = bitmap == null;
            if (z2) {
                if (TextUtils.isEmpty(spannableStringBuilder)) {
                    i6 = paddingBottom;
                    z = false;
                } else {
                    f = f10;
                    i = yz6VarA.l ? yz6VarA.m : v74Var.c;
                }
                i11 = i17 + 1;
                p74Var = this;
                paddingBottom = i6;
                f4 = f5;
                list = list2;
                height = i14;
                i10 = i15;
                size = i16;
                fW = f11;
            } else {
                f = f10;
                i = -16777216;
            }
            ?? r14 = hoxVar.i;
            if ((r14 == spannableStringBuilder || (r14 != 0 && r14.equals(spannableStringBuilder))) && Objects.equals(hoxVar.j, alignment) && hoxVar.k == bitmap && hoxVar.l == f12 && hoxVar.m == i20) {
                i2 = i19;
                if (Integer.valueOf(hoxVar.n).equals(Integer.valueOf(i2)) && hoxVar.o == f && Integer.valueOf(hoxVar.p).equals(Integer.valueOf(i18)) && hoxVar.q == f9 && hoxVar.r == f8 && hoxVar.s == v74Var.a && hoxVar.t == v74Var.b && hoxVar.u == i && hoxVar.w == v74Var.d && hoxVar.v == v74Var.e && Objects.equals(textPaint.getTypeface(), v74Var.f) && hoxVar.x == f11 && hoxVar.y == fW2 && hoxVar.z == f7 && hoxVar.A == paddingLeft && hoxVar.B == paddingTop && hoxVar.C == width && hoxVar.D == paddingBottom) {
                    hoxVar.a(canvas2, z2);
                    i6 = paddingBottom;
                    z = false;
                }
                i11 = i17 + 1;
                p74Var = this;
                paddingBottom = i6;
                f4 = f5;
                list = list2;
                height = i14;
                i10 = i15;
                size = i16;
                fW = f11;
            } else {
                i2 = i19;
            }
            zxm zxmVar = na3.a;
            if (spannableStringBuilder == 0) {
                i4 = width;
                paddingBottom = paddingBottom;
                z2 = z2;
            } else {
                int length = spannableStringBuilder.length();
                int iCharCount = 0;
                while (true) {
                    if (iCharCount < length) {
                        int iCodePointAt = Character.codePointAt((CharSequence) spannableStringBuilder, iCharCount);
                        int i21 = length;
                        byte directionality = Character.getDirectionality(iCodePointAt);
                        int i22 = iCharCount;
                        if (directionality == 1 || directionality == 2 || directionality == 16 || directionality == 17) {
                            BidiFormatter bidiFormatter = BidiFormatter.getInstance();
                            if (spannableStringBuilder instanceof Spanned) {
                                spanned = (Spanned) spannableStringBuilder;
                                Object[] spans = spanned.getSpans(0, spannableStringBuilder.length(), Object.class);
                                int[] iArr3 = new int[spans.length];
                                iArr = new int[spans.length];
                                Arrays.fill(iArr3, -1);
                                Arrays.fill(iArr, -1);
                                objArr = spans;
                                iArr2 = iArr3;
                            } else {
                                objArr = null;
                                iArr = null;
                                spanned = null;
                                iArr2 = null;
                            }
                            int[] iArr4 = iArr;
                            if (spannableStringBuilder.toString().contains(ServerSentEventKt.END_OF_LINE)) {
                                listS = na3.b.S(spannableStringBuilder);
                                i3 = 2;
                            } else {
                                listS = na3.a.S(spannableStringBuilder);
                                i3 = 1;
                            }
                            List<String> list3 = listS;
                            ArrayList arrayList = new ArrayList(list3.size());
                            int i23 = 0;
                            int i24 = 0;
                            for (String str : list3) {
                                int i25 = i3;
                                int i26 = width;
                                String strUnicodeWrap = bidiFormatter.unicodeWrap(str, TextDirectionHeuristics.LTR);
                                if (objArr != null) {
                                    spanned.getClass();
                                    iArr2.getClass();
                                    iArr4.getClass();
                                    int length2 = strUnicodeWrap.length() - str.length();
                                    if (length2 > 0) {
                                        i24++;
                                    }
                                    for (int i27 = 0; i27 < objArr.length; i27 = i5 + 1) {
                                        if (iArr2[i27] >= 0 || spanned.getSpanStart(objArr[i27]) < i23) {
                                            i5 = i27;
                                        } else {
                                            i5 = i27;
                                            if (spanned.getSpanStart(objArr[i27]) < str.length() + i23) {
                                                iArr2[i5] = i24;
                                            }
                                        }
                                        if (iArr4[i5] < 0 && spanned.getSpanEnd(objArr[i5]) - 1 >= i23 && spanned.getSpanEnd(objArr[i5]) - 1 < str.length() + i23) {
                                            iArr4[i5] = i24;
                                        }
                                    }
                                    int length3 = str.length() + i25 + i23;
                                    if (length2 > 0) {
                                        i24++;
                                    }
                                    i23 = length3;
                                }
                                arrayList.add(strUnicodeWrap);
                                width = i26;
                                i3 = i25;
                                bidiFormatter = bidiFormatter;
                            }
                            i4 = width;
                            spannableStringBuilder = new SpannableStringBuilder(na3.c.c(arrayList));
                            if (objArr != null) {
                                spanned.getClass();
                                iArr2.getClass();
                                iArr4.getClass();
                                int i28 = 0;
                                while (i28 < objArr.length) {
                                    int spanStart = spanned.getSpanStart(objArr[i28]) + iArr2[i28];
                                    int spanEnd = spanned.getSpanEnd(objArr[i28]) + iArr4[i28];
                                    int spanFlags = spanned.getSpanFlags(objArr[i28]);
                                    Object[] objArr2 = objArr;
                                    if (spanStart < 0 || spanStart >= spannableStringBuilder.length() || spanEnd < 0 || spanEnd > spannableStringBuilder.length()) {
                                        StringBuilder sbS = d6e.s(spanStart, spanEnd, "Span out of bounds: start=", ",end=", ",len=");
                                        sbS.append(spannableStringBuilder.length());
                                        sm30.I("BidiUtils", sbS.toString());
                                    } else {
                                        spannableStringBuilder.setSpan(objArr2[i28], spanStart, spanEnd, spanFlags);
                                    }
                                    i28++;
                                    objArr = objArr2;
                                }
                            }
                        } else {
                            iCharCount = Character.charCount(iCodePointAt) + i22;
                            length = i21;
                        }
                    } else {
                        i4 = width;
                        paddingBottom = paddingBottom;
                        z2 = z2;
                    }
                }
            }
            hoxVar.i = spannableStringBuilder;
            hoxVar.j = alignment;
            hoxVar.k = bitmap;
            hoxVar.l = f12;
            hoxVar.m = i20;
            hoxVar.n = i2;
            hoxVar.o = f;
            hoxVar.p = i18;
            hoxVar.q = f9;
            hoxVar.r = f8;
            hoxVar.s = v74Var.a;
            hoxVar.t = v74Var.b;
            hoxVar.u = i;
            hoxVar.w = v74Var.d;
            hoxVar.v = v74Var.e;
            textPaint.setTypeface(v74Var.f);
            f11 = f11;
            hoxVar.x = f11;
            hoxVar.y = fW2;
            hoxVar.z = f7;
            hoxVar.A = paddingLeft;
            hoxVar.B = paddingTop;
            width = i4;
            hoxVar.C = width;
            i6 = paddingBottom;
            hoxVar.D = i6;
            if (z2) {
                hoxVar.i.getClass();
                CharSequence charSequence = hoxVar.i;
                SpannableStringBuilder spannableStringBuilder2 = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(hoxVar.i);
                int i29 = hoxVar.C - hoxVar.A;
                int i30 = hoxVar.D - hoxVar.B;
                textPaint.setTextSize(hoxVar.x);
                int i31 = (int) ((hoxVar.x * 0.125f) + 0.5f);
                int i32 = i31 * 2;
                int i33 = i29 - i32;
                float f13 = hoxVar.q;
                if (f13 != -3.4028235E38f) {
                    i33 = (int) (i33 * f13);
                }
                int i34 = i33;
                if (i34 <= 0) {
                    sm30.I("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
                    f11 = f11;
                } else {
                    if (hoxVar.y > f5) {
                        i8 = 0;
                        spannableStringBuilder2.setSpan(new AbsoluteSizeSpan((int) hoxVar.y), 0, spannableStringBuilder2.length(), 16711680);
                    } else {
                        i8 = 0;
                    }
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder2);
                    if (hoxVar.w == 1) {
                        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder3.getSpans(i8, spannableStringBuilder3.length(), ForegroundColorSpan.class);
                        int i35 = 0;
                        for (int length4 = foregroundColorSpanArr.length; i35 < length4; length4 = length4) {
                            spannableStringBuilder3.removeSpan(foregroundColorSpanArr[i35]);
                            i35++;
                        }
                    }
                    if (Color.alpha(hoxVar.t) > 0) {
                        int i36 = hoxVar.w;
                        if (i36 == 0 || i36 == 2) {
                            spannableStringBuilder2.setSpan(new BackgroundColorSpan(hoxVar.t), 0, spannableStringBuilder2.length(), 16711680);
                        } else {
                            spannableStringBuilder3.setSpan(new BackgroundColorSpan(hoxVar.t), 0, spannableStringBuilder3.length(), 16711680);
                        }
                    }
                    Layout.Alignment alignment2 = hoxVar.j;
                    if (alignment2 == null) {
                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                    }
                    Layout.Alignment alignment3 = alignment2;
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, r1, i34, alignment3, hoxVar.d, hoxVar.e, true);
                    hoxVar.E = staticLayout;
                    int height2 = staticLayout.getHeight();
                    int i37 = 0;
                    int iMax2 = 0;
                    for (int lineCount = hoxVar.E.getLineCount(); i37 < lineCount; lineCount = lineCount) {
                        iMax2 = Math.max((int) Math.ceil(hoxVar.E.getLineWidth(i37)), iMax2);
                        i37++;
                        height2 = height2;
                    }
                    int i38 = height2;
                    int i39 = ((hoxVar.q == -3.4028235E38f || iMax2 >= i34) ? iMax2 : i34) + i32;
                    float f14 = hoxVar.o;
                    if (f14 != -3.4028235E38f) {
                        int iRound2 = Math.round(i29 * f14);
                        int i40 = hoxVar.A;
                        int i41 = iRound2 + i40;
                        int i42 = hoxVar.p;
                        if (i42 == 1) {
                            i41 = ((i41 * 2) - i39) / 2;
                        } else if (i42 == 2) {
                            i41 -= i39;
                        }
                        iMax = Math.max(i41, i40);
                        iMin = Math.min(iMax + i39, hoxVar.C);
                    } else {
                        iMax = hoxVar.A + ((i29 - i39) / 2);
                        iMin = iMax + i39;
                    }
                    int i43 = iMin - iMax;
                    if (i43 <= 0) {
                        sm30.I("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
                    } else {
                        float f15 = hoxVar.l;
                        if (f15 != -3.4028235E38f) {
                            if (hoxVar.m == 0) {
                                iRound = Math.round(i30 * f15) + hoxVar.B;
                                int i44 = hoxVar.n;
                                if (i44 == 2) {
                                    iRound -= i38;
                                } else if (i44 == 1) {
                                    iRound = ((iRound * 2) - i38) / 2;
                                }
                                z = false;
                            } else {
                                z = false;
                                int lineBottom = hoxVar.E.getLineBottom(0) - hoxVar.E.getLineTop(0);
                                float f16 = hoxVar.l;
                                iRound = f16 >= f5 ? Math.round(f16 * lineBottom) + hoxVar.B : (Math.round((f16 + 1.0f) * lineBottom) + hoxVar.D) - i38;
                            }
                            int i45 = iRound + i38;
                            int i46 = hoxVar.D;
                            if (i45 > i46) {
                                iRound = i46 - i38;
                            } else {
                                int i47 = hoxVar.B;
                                if (iRound < i47) {
                                    iRound = i47;
                                }
                            }
                        } else {
                            z = false;
                            iRound = (hoxVar.D - i38) - ((int) (i30 * hoxVar.z));
                        }
                        hoxVar.E = new StaticLayout(spannableStringBuilder4, r1, i43, alignment3, hoxVar.d, hoxVar.e, true);
                        hoxVar.F = new StaticLayout(spannableStringBuilder3, textPaint, i43, alignment3, hoxVar.d, hoxVar.e, true);
                        hoxVar.G = iMax;
                        hoxVar.H = iRound;
                        hoxVar.I = i31;
                    }
                }
                z = false;
            } else {
                f11 = f11;
                z = false;
                hoxVar.k.getClass();
                Bitmap bitmap2 = hoxVar.k;
                int i48 = hoxVar.C;
                int i49 = hoxVar.A;
                int i50 = hoxVar.D;
                int i51 = hoxVar.B;
                float f17 = i48 - i49;
                float f18 = (hoxVar.o * f17) + i49;
                float f19 = i50 - i51;
                float f20 = (hoxVar.l * f19) + i51;
                int iRound3 = Math.round(f17 * hoxVar.q);
                float f21 = hoxVar.r;
                int iRound4 = f21 != -3.4028235E38f ? Math.round(f19 * f21) : Math.round((bitmap2.getHeight() / bitmap2.getWidth()) * iRound3);
                int i52 = hoxVar.p;
                if (i52 == 2) {
                    f2 = iRound3;
                } else {
                    if (i52 == 1) {
                        f2 = iRound3 / 2;
                    }
                    int iRound5 = Math.round(f18);
                    i7 = hoxVar.n;
                    if (i7 == 2) {
                        f3 = iRound4;
                    } else {
                        if (i7 == 1) {
                            f3 = iRound4 / 2;
                        }
                        int iRound6 = Math.round(f20);
                        hoxVar.J = new Rect(iRound5, iRound6, iRound3 + iRound5, iRound4 + iRound6);
                    }
                    f20 -= f3;
                    int iRound7 = Math.round(f20);
                    hoxVar.J = new Rect(iRound5, iRound7, iRound3 + iRound5, iRound4 + iRound7);
                }
                f18 -= f2;
                int iRound8 = Math.round(f18);
                i7 = hoxVar.n;
                if (i7 == 2) {
                    f3 = iRound4;
                } else {
                    if (i7 == 1) {
                        f3 = iRound4 / 2;
                    }
                    int iRound9 = Math.round(f20);
                    hoxVar.J = new Rect(iRound8, iRound9, iRound3 + iRound8, iRound4 + iRound9);
                }
                f20 -= f3;
                int iRound10 = Math.round(f20);
                hoxVar.J = new Rect(iRound8, iRound10, iRound3 + iRound8, iRound4 + iRound10);
            }
            canvas2 = canvas;
            hoxVar.a(canvas2, z2);
            i11 = i17 + 1;
            p74Var = this;
            paddingBottom = i6;
            f4 = f5;
            list = list2;
            height = i14;
            i10 = i15;
            size = i16;
            fW = f11;
        }
    }
}
