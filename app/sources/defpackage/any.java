package defpackage;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import io.ktor.sse.ServerSentEventKt;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class any extends v33 {
    public final StringBuilder D;
    public final StringBuilder E;
    public final StringBuilder F;
    public final StringBuilder G;
    public final RectF H;
    public final Matrix I;
    public final xmy J;
    public final xmy K;
    public final HashMap L;
    public final qjj M;
    public final ArrayList N;
    public final ArrayList O;
    public final smy P;
    public final ylj Q;
    public final elj R;
    public final wny S;
    public final yz4 T;
    public xb20 U;
    public final yz4 V;
    public xb20 W;
    public final ecd X;
    public xb20 Y;
    public final ecd Z;
    public xb20 a0;
    public final yz4 b0;
    public xb20 c0;
    public xb20 d0;
    public final yz4 e0;
    public final yz4 f0;
    public final yz4 g0;

    public any(ylj yljVar, rrh rrhVar) {
        n640 n640Var;
        n640 n640Var2;
        ib1 ib1Var;
        n640 n640Var3;
        ib1 ib1Var2;
        n640 n640Var4;
        ib1 ib1Var3;
        xs4 xs4Var;
        ib1 ib1Var4;
        xs4 xs4Var2;
        jb1 jb1Var;
        xs4 xs4Var3;
        jb1 jb1Var2;
        xs4 xs4Var4;
        ib1 ib1Var5;
        xs4 xs4Var5;
        ib1 ib1Var6;
        super(yljVar, rrhVar);
        this.D = new StringBuilder(2);
        this.E = new StringBuilder(0);
        this.F = new StringBuilder(0);
        this.G = new StringBuilder(0);
        this.H = new RectF();
        this.I = new Matrix();
        xmy xmyVar = new xmy(1);
        xmyVar.setStyle(Paint.Style.FILL);
        this.J = xmyVar;
        xmy xmyVar2 = new xmy(1);
        xmyVar2.setStyle(Paint.Style.STROKE);
        this.K = xmyVar2;
        this.L = new HashMap();
        this.M = new qjj((Object) null);
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.S = wny.INDEX;
        this.Q = yljVar;
        this.R = rrhVar.b;
        smy smyVar = new smy((List) rrhVar.q.c);
        this.P = smyVar;
        smyVar.a(this);
        f(smyVar);
        zk60 zk60Var = rrhVar.r;
        if (zk60Var != null && (xs4Var5 = (xs4) zk60Var.c) != null && (ib1Var6 = (ib1) xs4Var5.d) != null) {
            t33 t33VarA0 = ib1Var6.a0();
            this.T = (yz4) t33VarA0;
            t33VarA0.a(this);
            f(t33VarA0);
        }
        if (zk60Var != null && (xs4Var4 = (xs4) zk60Var.c) != null && (ib1Var5 = (ib1) xs4Var4.e) != null) {
            t33 t33VarA1 = ib1Var5.a0();
            this.V = (yz4) t33VarA1;
            t33VarA1.a(this);
            f(t33VarA1);
        }
        if (zk60Var != null && (xs4Var3 = (xs4) zk60Var.c) != null && (jb1Var2 = (jb1) xs4Var3.f) != null) {
            ecd ecdVarA0 = jb1Var2.a0();
            this.X = ecdVarA0;
            ecdVarA0.a(this);
            f(ecdVarA0);
        }
        if (zk60Var != null && (xs4Var2 = (xs4) zk60Var.c) != null && (jb1Var = (jb1) xs4Var2.g) != null) {
            ecd ecdVarA1 = jb1Var.a0();
            this.Z = ecdVarA1;
            ecdVarA1.a(this);
            f(ecdVarA1);
        }
        if (zk60Var != null && (xs4Var = (xs4) zk60Var.c) != null && (ib1Var4 = (ib1) xs4Var.c) != null) {
            t33 t33VarA2 = ib1Var4.a0();
            this.b0 = (yz4) t33VarA2;
            t33VarA2.a(this);
            f(t33VarA2);
        }
        if (zk60Var != null && (n640Var4 = (n640) zk60Var.d) != null && (ib1Var3 = (ib1) n640Var4.c) != null) {
            t33 t33VarA3 = ib1Var3.a0();
            this.e0 = (yz4) t33VarA3;
            t33VarA3.a(this);
            f(t33VarA3);
        }
        if (zk60Var != null && (n640Var3 = (n640) zk60Var.d) != null && (ib1Var2 = (ib1) n640Var3.d) != null) {
            t33 t33VarA4 = ib1Var2.a0();
            this.f0 = (yz4) t33VarA4;
            t33VarA4.a(this);
            f(t33VarA4);
        }
        if (zk60Var != null && (n640Var2 = (n640) zk60Var.d) != null && (ib1Var = (ib1) n640Var2.e) != null) {
            t33 t33VarA5 = ib1Var.a0();
            this.g0 = (yz4) t33VarA5;
            t33VarA5.a(this);
            f(t33VarA5);
        }
        if (zk60Var == null || (n640Var = (n640) zk60Var.d) == null) {
            return;
        }
        this.S = (wny) n640Var.f;
    }

    public static void s(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void t(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // defpackage.v33, defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        super.d(s39Var, obj);
        PointF pointF = gmj.a;
        if (obj == 1) {
            xb20 xb20Var = this.U;
            if (xb20Var != null) {
                m(xb20Var);
            }
            if (s39Var == null) {
                this.U = null;
                return;
            }
            xb20 xb20Var2 = new xb20(s39Var, null);
            this.U = xb20Var2;
            xb20Var2.a(this);
            f(this.U);
            return;
        }
        if (obj == 2) {
            xb20 xb20Var3 = this.W;
            if (xb20Var3 != null) {
                m(xb20Var3);
            }
            if (s39Var == null) {
                this.W = null;
                return;
            }
            xb20 xb20Var4 = new xb20(s39Var, null);
            this.W = xb20Var4;
            xb20Var4.a(this);
            f(this.W);
            return;
        }
        if (obj == gmj.q) {
            xb20 xb20Var5 = this.Y;
            if (xb20Var5 != null) {
                m(xb20Var5);
            }
            if (s39Var == null) {
                this.Y = null;
                return;
            }
            xb20 xb20Var6 = new xb20(s39Var, null);
            this.Y = xb20Var6;
            xb20Var6.a(this);
            f(this.Y);
            return;
        }
        if (obj == gmj.r) {
            xb20 xb20Var7 = this.a0;
            if (xb20Var7 != null) {
                m(xb20Var7);
            }
            if (s39Var == null) {
                this.a0 = null;
                return;
            }
            xb20 xb20Var8 = new xb20(s39Var, null);
            this.a0 = xb20Var8;
            xb20Var8.a(this);
            f(this.a0);
            return;
        }
        if (obj == gmj.D) {
            xb20 xb20Var9 = this.c0;
            if (xb20Var9 != null) {
                m(xb20Var9);
            }
            if (s39Var == null) {
                this.c0 = null;
                return;
            }
            xb20 xb20Var10 = new xb20(s39Var, null);
            this.c0 = xb20Var10;
            xb20Var10.a(this);
            f(this.c0);
            return;
        }
        if (obj != gmj.K) {
            if (obj == gmj.M) {
                smy smyVar = this.P;
                smyVar.getClass();
                smyVar.k(new rmy(new dmj(), s39Var, new uk9()));
                return;
            }
            return;
        }
        xb20 xb20Var11 = this.d0;
        if (xb20Var11 != null) {
            m(xb20Var11);
        }
        if (s39Var == null) {
            this.d0 = null;
            return;
        }
        xb20 xb20Var12 = new xb20(s39Var, null);
        this.d0 = xb20Var12;
        xb20Var12.a(this);
        f(this.d0);
    }

    @Override // defpackage.v33, defpackage.ht9
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        elj eljVar = this.R;
        rectF.set(0.0f, 0.0f, eljVar.k.width(), eljVar.k.height());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0359  */
    /* JADX WARN: Code duplicated, block: B:102:0x0361  */
    /* JADX WARN: Code duplicated, block: B:120:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:123:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:127:0x0400  */
    /* JADX WARN: Code duplicated, block: B:129:0x0419  */
    /* JADX WARN: Code duplicated, block: B:131:0x0430  */
    /* JADX WARN: Code duplicated, block: B:133:0x0445 A[LOOP:7: B:132:0x0443->B:133:0x0445, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x0467  */
    /* JADX WARN: Code duplicated, block: B:138:0x0485  */
    /* JADX WARN: Code duplicated, block: B:139:0x048b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0499 A[LOOP:9: B:140:0x0493->B:142:0x0499, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:150:0x04ce A[LOOP:10: B:148:0x04c8->B:150:0x04ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:157:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:160:0x0506  */
    /* JADX WARN: Code duplicated, block: B:163:0x051f A[LOOP:13: B:158:0x0500->B:163:0x051f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:166:0x053a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0541  */
    /* JADX WARN: Code duplicated, block: B:170:0x055e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0527 A[EDGE_INSN: B:198:0x0527->B:164:0x0527 BREAK  A[LOOP:12: B:155:0x04f3->B:162:0x0514], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:24:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:29:0x0105  */
    /* JADX WARN: Code duplicated, block: B:31:0x0118  */
    /* JADX WARN: Code duplicated, block: B:34:0x0124  */
    /* JADX WARN: Code duplicated, block: B:36:0x0143  */
    /* JADX WARN: Code duplicated, block: B:37:0x0155  */
    /* JADX WARN: Code duplicated, block: B:39:0x0160  */
    /* JADX WARN: Code duplicated, block: B:40:0x0171  */
    /* JADX WARN: Code duplicated, block: B:42:0x0188 A[LOOP:4: B:41:0x0186->B:42:0x0188, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:49:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x0254  */
    /* JADX WARN: Code duplicated, block: B:76:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:78:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x0309  */
    /* JADX WARN: Code duplicated, block: B:84:0x030e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0312  */
    /* JADX WARN: Code duplicated, block: B:87:0x0316  */
    /* JADX WARN: Code duplicated, block: B:92:0x0347 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0349  */
    /* JADX WARN: Code duplicated, block: B:94:0x034c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x034e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0351  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v33
    public final void i(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        zt9 zt9VarI;
        Typeface typefaceCreateFromAsset;
        anc ancVar;
        HashMap map;
        Typeface typeface;
        HashMap map2;
        Typeface typeface2;
        Typeface typeface3;
        boolean zContains;
        boolean zContains2;
        int i2;
        float fFloatValue;
        float fC;
        List listAsList;
        int size;
        int i3;
        int length;
        PointF pointF;
        float f;
        float f2;
        List listX;
        int i4;
        zmy zmyVar;
        List list;
        byte b;
        String string;
        ArrayList arrayList;
        int length2;
        int i5;
        StringBuilder sb;
        int i6;
        String string2;
        String str;
        int i7;
        ArrayList arrayList2;
        byte b2;
        Bidi bidi;
        int runCount;
        byte[] bArr;
        Integer[] numArr;
        int i8;
        StringBuilder sb2;
        int i9;
        int runLevel;
        String strSubstring;
        StringBuilder sb3;
        int length3;
        Canvas canvas2;
        float fFloatValue2;
        float f3;
        int i10;
        PointF pointF2;
        float f4;
        float f5;
        List listX2;
        int i11;
        zmy zmyVar2;
        int i12;
        String str2;
        int i13;
        float f6;
        elj eljVar;
        dqd dqdVar;
        HashMap map3;
        ArrayList arrayList3;
        int size2;
        ArrayList arrayList4;
        int i14;
        List list2;
        int i15;
        xmy xmyVar;
        xmy xmyVar2;
        Path path;
        xmy xmyVar3;
        xmy xmyVar4;
        uk9 uk9Var = (uk9) this.P.f();
        elj eljVar2 = this.R;
        aqd aqdVar = (aqd) eljVar2.f.get(uk9Var.b);
        if (aqdVar == null) {
            return;
        }
        String str3 = aqdVar.c;
        String str4 = aqdVar.a;
        canvas.save();
        canvas.concat(matrix);
        r(uk9Var, i, 0);
        ylj yljVar = this.Q;
        Map map4 = yljVar.l;
        String str5 = "\n";
        int i16 = -1;
        ecd ecdVar = this.Z;
        int i17 = 0;
        byte b3 = 2;
        xmy xmyVar5 = this.J;
        xmy xmyVar6 = this.K;
        if (map4 != null || yljVar.b.h.d() <= 0) {
            xb20 xb20Var = this.d0;
            if (xb20Var == null || (typefaceCreateFromAsset = (Typeface) xb20Var.f()) == null) {
                Map map5 = yljVar.l;
                if (map5 == null) {
                    zt9VarI = yljVar.i();
                    if (zt9VarI != null) {
                        ancVar = (anc) zt9VarI.c;
                        ancVar.c = str4;
                        ancVar.d = str3;
                        map = (HashMap) zt9VarI.d;
                        typeface = (Typeface) map.get(ancVar);
                        if (typeface != null) {
                            typefaceCreateFromAsset = typeface;
                            str5 = "\n";
                        } else {
                            map2 = (HashMap) zt9VarI.e;
                            typeface2 = (Typeface) map2.get(str4);
                            if (typeface2 != null) {
                                typefaceCreateFromAsset = typeface2;
                            } else {
                                typeface3 = aqdVar.d;
                                if (typeface3 != null) {
                                    typefaceCreateFromAsset = typeface3;
                                } else {
                                    StringBuilder sbV = d6e.v("fonts/", str4);
                                    sbV.append((String) zt9VarI.g);
                                    typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) zt9VarI.f, sbV.toString());
                                    map2.put(str4, typefaceCreateFromAsset);
                                }
                            }
                            zContains = str3.contains("Italic");
                            zContains2 = str3.contains("Bold");
                            if (!zContains && zContains2) {
                                i2 = 3;
                            } else if (zContains) {
                                i2 = 2;
                            } else if (zContains2) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            if (typefaceCreateFromAsset.getStyle() != i2) {
                                typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i2);
                            }
                            map.put(ancVar, typefaceCreateFromAsset);
                        }
                    } else {
                        str5 = "\n";
                        typefaceCreateFromAsset = null;
                    }
                } else {
                    if (map5.containsKey(str4)) {
                        typefaceCreateFromAsset = (Typeface) map5.get(str4);
                    } else {
                        String str6 = aqdVar.b;
                        if (map5.containsKey(str6)) {
                            typefaceCreateFromAsset = (Typeface) map5.get(str6);
                        } else {
                            String strO = d6e.o(str4, "-", str3);
                            if (map5.containsKey(strO)) {
                                typefaceCreateFromAsset = (Typeface) map5.get(strO);
                            } else {
                                zt9VarI = yljVar.i();
                                if (zt9VarI != null) {
                                    ancVar = (anc) zt9VarI.c;
                                    ancVar.c = str4;
                                    ancVar.d = str3;
                                    map = (HashMap) zt9VarI.d;
                                    typeface = (Typeface) map.get(ancVar);
                                    if (typeface != null) {
                                        typefaceCreateFromAsset = typeface;
                                    } else {
                                        map2 = (HashMap) zt9VarI.e;
                                        typeface2 = (Typeface) map2.get(str4);
                                        if (typeface2 != null) {
                                            typefaceCreateFromAsset = typeface2;
                                        } else {
                                            typeface3 = aqdVar.d;
                                            if (typeface3 != null) {
                                                typefaceCreateFromAsset = typeface3;
                                            } else {
                                                StringBuilder sbV2 = d6e.v("fonts/", str4);
                                                sbV2.append((String) zt9VarI.g);
                                                typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) zt9VarI.f, sbV2.toString());
                                                map2.put(str4, typefaceCreateFromAsset);
                                            }
                                        }
                                        zContains = str3.contains("Italic");
                                        zContains2 = str3.contains("Bold");
                                        if (!zContains) {
                                            if (zContains) {
                                                i2 = 2;
                                            } else if (zContains2) {
                                                i2 = 1;
                                            } else {
                                                i2 = 0;
                                            }
                                        } else if (zContains) {
                                            i2 = 2;
                                        } else if (zContains2) {
                                            i2 = 1;
                                        } else {
                                            i2 = 0;
                                        }
                                        if (typefaceCreateFromAsset.getStyle() != i2) {
                                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i2);
                                        }
                                        map.put(ancVar, typefaceCreateFromAsset);
                                    }
                                } else {
                                    str5 = "\n";
                                    typefaceCreateFromAsset = null;
                                }
                            }
                        }
                    }
                    str5 = "\n";
                }
                if (typefaceCreateFromAsset == null) {
                    typefaceCreateFromAsset = aqdVar.d;
                }
            } else {
                str5 = "\n";
            }
            if (typefaceCreateFromAsset != null) {
                String str7 = uk9Var.a;
                xmyVar5.setTypeface(typefaceCreateFromAsset);
                xb20 xb20Var2 = this.c0;
                float fFloatValue3 = xb20Var2 != null ? ((Float) xb20Var2.f()).floatValue() : uk9Var.c;
                xmyVar5.setTextSize(ib20.c() * fFloatValue3);
                xmyVar6.setTypeface(xmyVar5.getTypeface());
                xmyVar6.setTextSize(xmyVar5.getTextSize());
                float f7 = uk9Var.e / 10.0f;
                xb20 xb20Var3 = this.a0;
                if (xb20Var3 != null) {
                    fFloatValue = ((Float) xb20Var3.f()).floatValue();
                } else {
                    if (ecdVar != null) {
                        fFloatValue = ((Float) ecdVar.f()).floatValue();
                    }
                    fC = ((ib20.c() * f7) * fFloatValue3) / 100.0f;
                    listAsList = Arrays.asList(str7.replaceAll(ServerSentEventKt.END_OF_LINE, "\r").replaceAll("\u0003", "\r").replaceAll(str5, "\r").split("\r"));
                    size = listAsList.size();
                    i3 = 0;
                    length = 0;
                    while (i3 < size) {
                        String str8 = (String) listAsList.get(i3);
                        pointF = uk9Var.m;
                        if (pointF == null) {
                            f = 0.0f;
                        } else {
                            f = pointF.x;
                        }
                        f2 = fC;
                        i4 = 0;
                        for (listX = x(str8, f, aqdVar, 0.0f, f2, false); i4 < listX.size(); listX = listX) {
                            zmyVar = (zmy) listX.get(i4);
                            i16++;
                            canvas.save();
                            if (w(canvas, uk9Var, i16, xmyVar5.measureText(zmyVar.a))) {
                                string = zmyVar.a;
                                if (Bidi.requiresBidi(string.toCharArray(), 0, string.length())) {
                                    bidi = new Bidi(string, -2);
                                    runCount = bidi.getRunCount();
                                    bArr = new byte[runCount];
                                    numArr = new Integer[runCount];
                                    i8 = 0;
                                    while (i8 < runCount) {
                                        bArr[i8] = (byte) bidi.getRunLevel(i8);
                                        numArr[i8] = Integer.valueOf(i8);
                                        i8++;
                                        listAsList = listAsList;
                                    }
                                    list = listAsList;
                                    Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                                    sb2 = this.F;
                                    sb2.setLength(0);
                                    i9 = 0;
                                    while (i9 < runCount) {
                                        int iIntValue = numArr[i9].intValue();
                                        int i18 = runCount;
                                        int runStart = bidi.getRunStart(iIntValue);
                                        Integer[] numArr2 = numArr;
                                        int runLimit = bidi.getRunLimit(iIntValue);
                                        runLevel = bidi.getRunLevel(iIntValue);
                                        strSubstring = string.substring(runStart, runLimit);
                                        if ((runLevel & 1) == 0) {
                                            sb2.append(strSubstring);
                                        } else {
                                            sb3 = this.G;
                                            length3 = 0;
                                            sb3.setLength(0);
                                            while (length3 < strSubstring.length()) {
                                                String strQ = q(length3, strSubstring);
                                                sb3.insert(0, strQ);
                                                length3 += strQ.length();
                                                strSubstring = strSubstring;
                                            }
                                            sb2.append((CharSequence) sb3);
                                        }
                                        i9++;
                                        runCount = i18;
                                        numArr = numArr2;
                                        bidi = bidi;
                                    }
                                    string = sb2.toString();
                                } else {
                                    list = listAsList;
                                }
                                arrayList = this.N;
                                arrayList.clear();
                                length2 = 0;
                                while (length2 < string.length()) {
                                    String strQ2 = q(length2, string);
                                    arrayList.add(strQ2);
                                    length2 += strQ2.length();
                                }
                                i5 = 0;
                                while (i5 < arrayList.size()) {
                                    sb = this.E;
                                    sb.setLength(0);
                                    sb.append((String) arrayList.get(i5));
                                    i6 = i5 + 1;
                                    while (i6 < arrayList.size()) {
                                        str = (String) arrayList.get(i6);
                                        i7 = 0;
                                        while (true) {
                                            if (i7 < str.length()) {
                                                break;
                                            }
                                            arrayList2 = arrayList;
                                            b2 = b3;
                                            if (Character.getDirectionality(str.codePointAt(i7)) == b2) {
                                                break;
                                            }
                                            i7++;
                                            b3 = b2;
                                            arrayList = arrayList2;
                                        }
                                        sb.insert(0, str);
                                        i6++;
                                        b3 = b2;
                                        arrayList = arrayList2;
                                    }
                                    ArrayList arrayList5 = arrayList;
                                    byte b4 = b3;
                                    string2 = sb.toString();
                                    r(uk9Var, i, i5 + length);
                                    if (uk9Var.k) {
                                        s(string2, xmyVar5, canvas);
                                        s(string2, xmyVar6, canvas);
                                    } else {
                                        s(string2, xmyVar6, canvas);
                                        s(string2, xmyVar5, canvas);
                                    }
                                    canvas.translate(xmyVar5.measureText(string2) + f2, 0.0f);
                                    b3 = b4;
                                    i5 = i6;
                                    arrayList = arrayList5;
                                }
                                b = b3;
                            } else {
                                f2 = f2;
                                i16 = i16;
                                list = listAsList;
                                b = b3;
                            }
                            length += zmyVar.a.length();
                            canvas.restore();
                            i4++;
                            aqdVar = aqdVar;
                            b3 = b;
                            f2 = f2;
                            listAsList = list;
                        }
                        i3++;
                        aqdVar = aqdVar;
                        fC = f2;
                    }
                }
                f7 += fFloatValue;
                fC = ((ib20.c() * f7) * fFloatValue3) / 100.0f;
                listAsList = Arrays.asList(str7.replaceAll(ServerSentEventKt.END_OF_LINE, "\r").replaceAll("\u0003", "\r").replaceAll(str5, "\r").split("\r"));
                size = listAsList.size();
                i3 = 0;
                length = 0;
                while (i3 < size) {
                    String str9 = (String) listAsList.get(i3);
                    pointF = uk9Var.m;
                    if (pointF == null) {
                        f = 0.0f;
                    } else {
                        f = pointF.x;
                    }
                    f2 = fC;
                    i4 = 0;
                    while (i4 < listX.size()) {
                        zmyVar = (zmy) listX.get(i4);
                        i16++;
                        canvas.save();
                        if (w(canvas, uk9Var, i16, xmyVar5.measureText(zmyVar.a))) {
                            string = zmyVar.a;
                            if (Bidi.requiresBidi(string.toCharArray(), 0, string.length())) {
                                bidi = new Bidi(string, -2);
                                runCount = bidi.getRunCount();
                                bArr = new byte[runCount];
                                numArr = new Integer[runCount];
                                i8 = 0;
                                while (i8 < runCount) {
                                    bArr[i8] = (byte) bidi.getRunLevel(i8);
                                    numArr[i8] = Integer.valueOf(i8);
                                    i8++;
                                    listAsList = listAsList;
                                }
                                list = listAsList;
                                Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                                sb2 = this.F;
                                sb2.setLength(0);
                                i9 = 0;
                                while (i9 < runCount) {
                                    int iIntValue2 = numArr[i9].intValue();
                                    int i19 = runCount;
                                    int runStart2 = bidi.getRunStart(iIntValue2);
                                    Integer[] numArr3 = numArr;
                                    int runLimit2 = bidi.getRunLimit(iIntValue2);
                                    runLevel = bidi.getRunLevel(iIntValue2);
                                    strSubstring = string.substring(runStart2, runLimit2);
                                    if ((runLevel & 1) == 0) {
                                        sb2.append(strSubstring);
                                    } else {
                                        sb3 = this.G;
                                        length3 = 0;
                                        sb3.setLength(0);
                                        while (length3 < strSubstring.length()) {
                                            String strQ3 = q(length3, strSubstring);
                                            sb3.insert(0, strQ3);
                                            length3 += strQ3.length();
                                            strSubstring = strSubstring;
                                        }
                                        sb2.append((CharSequence) sb3);
                                    }
                                    i9++;
                                    runCount = i19;
                                    numArr = numArr3;
                                    bidi = bidi;
                                }
                                string = sb2.toString();
                            } else {
                                list = listAsList;
                            }
                            arrayList = this.N;
                            arrayList.clear();
                            length2 = 0;
                            while (length2 < string.length()) {
                                String strQ4 = q(length2, string);
                                arrayList.add(strQ4);
                                length2 += strQ4.length();
                            }
                            i5 = 0;
                            while (i5 < arrayList.size()) {
                                sb = this.E;
                                sb.setLength(0);
                                sb.append((String) arrayList.get(i5));
                                i6 = i5 + 1;
                                while (i6 < arrayList.size()) {
                                    str = (String) arrayList.get(i6);
                                    i7 = 0;
                                    while (true) {
                                        if (i7 < str.length()) {
                                            break;
                                            break;
                                        }
                                        arrayList2 = arrayList;
                                        b2 = b3;
                                        if (Character.getDirectionality(str.codePointAt(i7)) == b2) {
                                            break;
                                        }
                                        i7++;
                                        b3 = b2;
                                        arrayList = arrayList2;
                                    }
                                    sb.insert(0, str);
                                    i6++;
                                    b3 = b2;
                                    arrayList = arrayList2;
                                }
                                ArrayList arrayList6 = arrayList;
                                byte b5 = b3;
                                string2 = sb.toString();
                                r(uk9Var, i, i5 + length);
                                if (uk9Var.k) {
                                    s(string2, xmyVar5, canvas);
                                    s(string2, xmyVar6, canvas);
                                } else {
                                    s(string2, xmyVar6, canvas);
                                    s(string2, xmyVar5, canvas);
                                }
                                canvas.translate(xmyVar5.measureText(string2) + f2, 0.0f);
                                b3 = b5;
                                i5 = i6;
                                arrayList = arrayList6;
                            }
                            b = b3;
                        } else {
                            f2 = f2;
                            i16 = i16;
                            list = listAsList;
                            b = b3;
                        }
                        length += zmyVar.a.length();
                        canvas.restore();
                        i4++;
                        aqdVar = aqdVar;
                        b3 = b;
                        f2 = f2;
                        listAsList = list;
                    }
                    i3++;
                    aqdVar = aqdVar;
                    fC = f2;
                }
            }
            canvas2 = canvas;
        } else {
            xb20 xb20Var4 = this.c0;
            float fFloatValue4 = xb20Var4 != null ? ((Float) xb20Var4.f()).floatValue() : uk9Var.c;
            float f8 = 0.0f;
            float[] fArr = (float[]) ib20.e.get();
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f9 = ib20.f;
            fArr[2] = f9;
            fArr[3] = f9;
            float f10 = fFloatValue4 / 100.0f;
            matrix.mapPoints(fArr);
            xmy xmyVar7 = xmyVar5;
            ylj yljVar2 = yljVar;
            elj eljVar3 = eljVar2;
            String str10 = str3;
            Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
            List listAsList2 = Arrays.asList(uk9Var.a.replaceAll(ServerSentEventKt.END_OF_LINE, "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
            int size3 = listAsList2.size();
            float f11 = uk9Var.e / 10.0f;
            xb20 xb20Var5 = this.a0;
            if (xb20Var5 != null) {
                fFloatValue2 = ((Float) xb20Var5.f()).floatValue();
            } else {
                if (ecdVar != null) {
                    fFloatValue2 = ((Float) ecdVar.f()).floatValue();
                }
                f3 = f11;
                i10 = 0;
                while (i10 < size3) {
                    String str11 = (String) listAsList2.get(i10);
                    pointF2 = uk9Var.m;
                    if (pointF2 == null) {
                        f4 = f8;
                    } else {
                        f4 = pointF2.x;
                    }
                    f5 = f10;
                    i11 = i17;
                    for (listX2 = x(str11, f4, aqdVar, f5, f3, true); i11 < listX2.size(); listX2 = listX2) {
                        zmyVar2 = (zmy) listX2.get(i11);
                        i12 = i16 + 1;
                        canvas.save();
                        if (w(canvas, uk9Var, i12, zmyVar2.b)) {
                            str2 = zmyVar2.a;
                            i13 = i17;
                            while (i13 < str2.length()) {
                                List list3 = listAsList2;
                                String str12 = str10;
                                int iA = dqd.a(str2.charAt(i13), str4, str12);
                                int i20 = i11;
                                f6 = f3;
                                eljVar = eljVar3;
                                yvw yvwVar = eljVar.h;
                                yvwVar.getClass();
                                dqdVar = (dqd) ut3.h0(yvwVar, iA);
                                if (dqdVar == null) {
                                    eljVar3 = eljVar;
                                    str2 = str2;
                                    size3 = size3;
                                    i10 = i10;
                                    i12 = i12;
                                    xmyVar = xmyVar6;
                                    yljVar2 = yljVar2;
                                    xmyVar2 = xmyVar7;
                                } else {
                                    r(uk9Var, i, i13);
                                    map3 = this.L;
                                    if (map3.containsKey(dqdVar)) {
                                        list2 = (List) map3.get(dqdVar);
                                    } else {
                                        arrayList3 = dqdVar.a;
                                        size2 = arrayList3.size();
                                        arrayList4 = new ArrayList(size2);
                                        i14 = i17;
                                        while (i14 < size2) {
                                            arrayList4.add(new lb6(yljVar2, this, (zwv) arrayList3.get(i14), eljVar));
                                            size2 = size2;
                                            i14++;
                                            arrayList3 = arrayList3;
                                        }
                                        map3.put(dqdVar, arrayList4);
                                        list2 = arrayList4;
                                    }
                                    i15 = i17;
                                    while (i15 < list2.size()) {
                                        path = ((lb6) list2.get(i15)).getPath();
                                        elj eljVar4 = eljVar;
                                        path.computeBounds(this.H, i17);
                                        Matrix matrix2 = this.I;
                                        matrix2.reset();
                                        List list4 = list2;
                                        matrix2.preTranslate(f8, (-uk9Var.g) * ib20.c());
                                        matrix2.preScale(f5, f5);
                                        path.transform(matrix2);
                                        if (uk9Var.k) {
                                            xmyVar4 = xmyVar7;
                                            t(path, xmyVar4, canvas);
                                            xmyVar3 = xmyVar6;
                                            t(path, xmyVar3, canvas);
                                        } else {
                                            xmyVar3 = xmyVar6;
                                            xmyVar4 = xmyVar7;
                                            t(path, xmyVar3, canvas);
                                            t(path, xmyVar4, canvas);
                                        }
                                        i15++;
                                        xmyVar6 = xmyVar3;
                                        xmyVar7 = xmyVar4;
                                        list2 = list4;
                                        eljVar = eljVar4;
                                        i17 = 0;
                                        f8 = 0.0f;
                                    }
                                    eljVar3 = eljVar;
                                    xmyVar = xmyVar6;
                                    xmyVar2 = xmyVar7;
                                    canvas.translate((ib20.c() * ((float) dqdVar.c) * f5) + f6, 0.0f);
                                }
                                i13++;
                                xmyVar6 = xmyVar;
                                str10 = str12;
                                xmyVar7 = xmyVar2;
                                yljVar2 = yljVar2;
                                str2 = str2;
                                i11 = i20;
                                f3 = f6;
                                size3 = size3;
                                i10 = i10;
                                i12 = i12;
                                i17 = 0;
                                f8 = 0.0f;
                                listAsList2 = list3;
                            }
                        }
                        int i21 = i11;
                        float f12 = f3;
                        List list5 = listAsList2;
                        int i22 = size3;
                        int i23 = i10;
                        int i24 = i12;
                        xmy xmyVar8 = xmyVar6;
                        ylj yljVar3 = yljVar2;
                        xmy xmyVar9 = xmyVar7;
                        String str13 = str10;
                        canvas.restore();
                        xmyVar6 = xmyVar8;
                        str10 = str13;
                        xmyVar7 = xmyVar9;
                        yljVar2 = yljVar3;
                        f3 = f12;
                        size3 = i22;
                        i10 = i23;
                        i16 = i24;
                        i17 = 0;
                        f8 = 0.0f;
                        listAsList2 = list5;
                        i11 = i21 + 1;
                    }
                    i17 = 0;
                    f8 = 0.0f;
                    listAsList2 = listAsList2;
                    i10++;
                    f10 = f5;
                }
                canvas2 = canvas;
            }
            f11 += fFloatValue2;
            f3 = f11;
            i10 = 0;
            while (i10 < size3) {
                String str14 = (String) listAsList2.get(i10);
                pointF2 = uk9Var.m;
                if (pointF2 == null) {
                    f4 = f8;
                } else {
                    f4 = pointF2.x;
                }
                f5 = f10;
                i11 = i17;
                while (i11 < listX2.size()) {
                    zmyVar2 = (zmy) listX2.get(i11);
                    i12 = i16 + 1;
                    canvas.save();
                    if (w(canvas, uk9Var, i12, zmyVar2.b)) {
                        str2 = zmyVar2.a;
                        i13 = i17;
                        while (i13 < str2.length()) {
                            List list6 = listAsList2;
                            String str15 = str10;
                            int iA2 = dqd.a(str2.charAt(i13), str4, str15);
                            int i25 = i11;
                            f6 = f3;
                            eljVar = eljVar3;
                            yvw yvwVar2 = eljVar.h;
                            yvwVar2.getClass();
                            dqdVar = (dqd) ut3.h0(yvwVar2, iA2);
                            if (dqdVar == null) {
                                eljVar3 = eljVar;
                                str2 = str2;
                                size3 = size3;
                                i10 = i10;
                                i12 = i12;
                                xmyVar = xmyVar6;
                                yljVar2 = yljVar2;
                                xmyVar2 = xmyVar7;
                            } else {
                                r(uk9Var, i, i13);
                                map3 = this.L;
                                if (map3.containsKey(dqdVar)) {
                                    list2 = (List) map3.get(dqdVar);
                                } else {
                                    arrayList3 = dqdVar.a;
                                    size2 = arrayList3.size();
                                    arrayList4 = new ArrayList(size2);
                                    i14 = i17;
                                    while (i14 < size2) {
                                        arrayList4.add(new lb6(yljVar2, this, (zwv) arrayList3.get(i14), eljVar));
                                        size2 = size2;
                                        i14++;
                                        arrayList3 = arrayList3;
                                    }
                                    map3.put(dqdVar, arrayList4);
                                    list2 = arrayList4;
                                }
                                i15 = i17;
                                while (i15 < list2.size()) {
                                    path = ((lb6) list2.get(i15)).getPath();
                                    elj eljVar5 = eljVar;
                                    path.computeBounds(this.H, i17);
                                    Matrix matrix3 = this.I;
                                    matrix3.reset();
                                    List list7 = list2;
                                    matrix3.preTranslate(f8, (-uk9Var.g) * ib20.c());
                                    matrix3.preScale(f5, f5);
                                    path.transform(matrix3);
                                    if (uk9Var.k) {
                                        xmyVar4 = xmyVar7;
                                        t(path, xmyVar4, canvas);
                                        xmyVar3 = xmyVar6;
                                        t(path, xmyVar3, canvas);
                                    } else {
                                        xmyVar3 = xmyVar6;
                                        xmyVar4 = xmyVar7;
                                        t(path, xmyVar3, canvas);
                                        t(path, xmyVar4, canvas);
                                    }
                                    i15++;
                                    xmyVar6 = xmyVar3;
                                    xmyVar7 = xmyVar4;
                                    list2 = list7;
                                    eljVar = eljVar5;
                                    i17 = 0;
                                    f8 = 0.0f;
                                }
                                eljVar3 = eljVar;
                                xmyVar = xmyVar6;
                                xmyVar2 = xmyVar7;
                                canvas.translate((ib20.c() * ((float) dqdVar.c) * f5) + f6, 0.0f);
                            }
                            i13++;
                            xmyVar6 = xmyVar;
                            str10 = str15;
                            xmyVar7 = xmyVar2;
                            yljVar2 = yljVar2;
                            str2 = str2;
                            i11 = i25;
                            f3 = f6;
                            size3 = size3;
                            i10 = i10;
                            i12 = i12;
                            i17 = 0;
                            f8 = 0.0f;
                            listAsList2 = list6;
                        }
                    }
                    int i26 = i11;
                    float f13 = f3;
                    List list8 = listAsList2;
                    int i27 = size3;
                    int i28 = i10;
                    int i29 = i12;
                    xmy xmyVar10 = xmyVar6;
                    ylj yljVar4 = yljVar2;
                    xmy xmyVar11 = xmyVar7;
                    String str16 = str10;
                    canvas.restore();
                    xmyVar6 = xmyVar10;
                    str10 = str16;
                    xmyVar7 = xmyVar11;
                    yljVar2 = yljVar4;
                    f3 = f13;
                    size3 = i27;
                    i10 = i28;
                    i16 = i29;
                    i17 = 0;
                    f8 = 0.0f;
                    listAsList2 = list8;
                    i11 = i26 + 1;
                }
                i17 = 0;
                f8 = 0.0f;
                listAsList2 = listAsList2;
                i10++;
                f10 = f5;
            }
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final String q(int i, String str) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (Character.getType(iCodePointAt2) != 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        qjj qjjVar = this.M;
        if (qjjVar.b(j)) {
            return (String) qjjVar.c(j);
        }
        StringBuilder sb = this.D;
        sb.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            sb.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = sb.toString();
        qjjVar.g(j, string);
        return string;
    }

    public final void r(uk9 uk9Var, int i, int i2) {
        xb20 xb20Var = this.U;
        xmy xmyVar = this.J;
        if (xb20Var != null) {
            xmyVar.setColor(((Integer) xb20Var.f()).intValue());
        } else {
            yz4 yz4Var = this.T;
            if (yz4Var == null || !v(i2)) {
                xmyVar.setColor(uk9Var.h);
            } else {
                xmyVar.setColor(((Integer) yz4Var.f()).intValue());
            }
        }
        xb20 xb20Var2 = this.W;
        xmy xmyVar2 = this.K;
        if (xb20Var2 != null) {
            xmyVar2.setColor(((Integer) xb20Var2.f()).intValue());
        } else {
            yz4 yz4Var2 = this.V;
            if (yz4Var2 == null || !v(i2)) {
                xmyVar2.setColor(uk9Var.i);
            } else {
                xmyVar2.setColor(((Integer) yz4Var2.f()).intValue());
            }
        }
        t33 t33Var = this.w.p;
        int iIntValue = 100;
        int iIntValue2 = t33Var == null ? 100 : ((Integer) t33Var.f()).intValue();
        yz4 yz4Var3 = this.b0;
        if (yz4Var3 != null && v(i2)) {
            iIntValue = ((Integer) yz4Var3.f()).intValue();
        }
        int iRound = Math.round((((iIntValue / 100.0f) * ((iIntValue2 * 255.0f) / 100.0f)) * i) / 255.0f);
        xmyVar.setAlpha(iRound);
        xmyVar2.setAlpha(iRound);
        xb20 xb20Var3 = this.Y;
        if (xb20Var3 != null) {
            xmyVar2.setStrokeWidth(((Float) xb20Var3.f()).floatValue());
            return;
        }
        ecd ecdVar = this.X;
        if (ecdVar == null || !v(i2)) {
            xmyVar2.setStrokeWidth(ib20.c() * uk9Var.j);
        } else {
            xmyVar2.setStrokeWidth(((Float) ecdVar.f()).floatValue());
        }
    }

    public final zmy u(int i) {
        ArrayList arrayList = this.O;
        for (int size = arrayList.size(); size < i; size++) {
            zmy zmyVar = new zmy();
            zmyVar.a = "";
            zmyVar.b = 0.0f;
            arrayList.add(zmyVar);
        }
        return (zmy) arrayList.get(i - 1);
    }

    public final boolean v(int i) {
        yz4 yz4Var;
        int length = ((uk9) this.P.f()).a.length();
        yz4 yz4Var2 = this.e0;
        if (yz4Var2 == null || (yz4Var = this.f0) == null) {
            return true;
        }
        int iMin = Math.min(((Integer) yz4Var2.f()).intValue(), ((Integer) yz4Var.f()).intValue());
        int iMax = Math.max(((Integer) yz4Var2.f()).intValue(), ((Integer) yz4Var.f()).intValue());
        yz4 yz4Var3 = this.g0;
        if (yz4Var3 != null) {
            int iIntValue = ((Integer) yz4Var3.f()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.S == wny.INDEX) {
            return i >= iMin && i < iMax;
        }
        float f = (i / length) * 100.0f;
        return f >= ((float) iMin) && f < ((float) iMax);
    }

    public final boolean w(Canvas canvas, uk9 uk9Var, int i, float f) {
        PointF pointF = uk9Var.l;
        PointF pointF2 = uk9Var.m;
        float fC = ib20.c();
        float fA = h18.a(i, uk9Var.f, fC, pointF == null ? 0.0f : (uk9Var.f * fC) + pointF.y);
        if (this.Q.w && pointF2 != null && pointF != null && fA >= pointF.y + pointF2.y + uk9Var.c) {
            return false;
        }
        float f2 = pointF == null ? 0.0f : pointF.x;
        float f3 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = ymy.a[uk9Var.d.ordinal()];
        if (i2 == 1) {
            canvas.translate(f2, fA);
            return true;
        }
        if (i2 == 2) {
            canvas.translate((f2 + f3) - f, fA);
            return true;
        }
        if (i2 != 3) {
            return true;
        }
        canvas.translate(((f3 / 2.0f) + f2) - (f / 2.0f), fA);
        return true;
    }

    public final List x(String str, float f, aqd aqdVar, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                int iA = dqd.a(cCharAt, aqdVar.a, aqdVar.c);
                yvw yvwVar = this.R.h;
                yvwVar.getClass();
                dqd dqdVar = (dqd) ut3.h0(yvwVar, iA);
                if (dqdVar != null) {
                    fMeasureText = (ib20.c() * ((float) dqdVar.c) * f2) + f3;
                }
            } else {
                fMeasureText = this.J.measureText(str.substring(i4, i4 + 1)) + f3;
            }
            if (cCharAt == ' ') {
                z2 = true;
                f6 = fMeasureText;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = fMeasureText;
            } else {
                f5 += fMeasureText;
            }
            f4 += fMeasureText;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                zmy zmyVarU = u(i);
                if (i3 == i2) {
                    String strSubstring = str.substring(i2, i4);
                    String strTrim = strSubstring.trim();
                    float length = (f4 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f6);
                    zmyVarU.a = strTrim;
                    zmyVarU.b = length;
                    i2 = i4;
                    i3 = i2;
                    f4 = fMeasureText;
                    f5 = f4;
                } else {
                    String strSubstring2 = str.substring(i2, i3 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f4 - f5) - ((strSubstring2.length() - strTrim2.length()) * f6)) - f6;
                    zmyVarU.a = strTrim2;
                    zmyVarU.b = length2;
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            zmy zmyVarU2 = u(i);
            zmyVarU2.a = str.substring(i2);
            zmyVarU2.b = f4;
        }
        return this.O.subList(0, i);
    }
}
