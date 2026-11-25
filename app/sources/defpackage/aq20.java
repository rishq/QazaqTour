package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import ch.qos.logback.classic.Level;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aq20 implements kox {
    public static final u17 f;
    public final lop b = new lop();
    public final lop c = new lop();
    public final zp20 d;
    public Inflater e;

    static {
        ofg ofgVar = sfg.c;
        f = new u17(-9223372036854775807L, -9223372036854775807L, cqs.f);
    }

    public aq20(List list) {
        int i;
        zp20 zp20Var = new zp20();
        this.d = zp20Var;
        String strTrim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = va20.a;
        for (String str2 : strTrim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] strArrSplit = str2.substring(9).split(",", -1);
                zp20Var.f = new int[strArrSplit.length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    int[] iArr = zp20Var.f;
                    try {
                        i = Integer.parseInt(strArrSplit[i2].trim(), 16);
                    } catch (RuntimeException e) {
                        sm30.J("VobsubParser", "Parsing color failed", e);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] strArrSplit2 = str2.substring(6).trim().split("x", -1);
                if (strArrSplit2.length != 2) {
                    sm30.I("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        zp20Var.g = Integer.parseInt(strArrSplit2[0]);
                        zp20Var.h = Integer.parseInt(strArrSplit2[1]);
                        zp20Var.d = true;
                    } catch (RuntimeException e2) {
                        sm30.J("VobsubParser", "Parsing IDX failed", e2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x028c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0292  */
    /* JADX WARN: Code duplicated, block: B:106:0x0298  */
    /* JADX WARN: Code duplicated, block: B:92:0x0278  */
    /* JADX WARN: Code duplicated, block: B:95:0x027f  */
    /* JADX WARN: Failed to find 'out' block for switch in B:44:0x00c9. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.kox
    public final void o(byte[] bArr, int i, int i2, jox joxVar, q96 q96Var) {
        u17 u17Var;
        char c;
        long j;
        char c2;
        yz6 yz6Var;
        long j2;
        long j3;
        cqs cqsVarZ;
        long j4;
        Rect rect;
        lop lopVar = this.b;
        lopVar.K(i + i2, bArr);
        lopVar.M(i);
        Inflater inflater = this.e;
        if (inflater == null) {
            inflater = new Inflater();
            this.e = inflater;
        }
        String str = va20.a;
        if (lopVar.a() > 0 && lopVar.j() == 120) {
            lop lopVar2 = this.c;
            if (va20.K(lopVar, lopVar2, inflater)) {
                lopVar.K(lopVar2.c, lopVar2.a);
            }
        }
        zp20 zp20Var = this.d;
        long j5 = -9223372036854775807L;
        zp20Var.b = -9223372036854775807L;
        zp20Var.c = -9223372036854775807L;
        char c3 = 0;
        zp20Var.e = false;
        zp20Var.i = null;
        zp20Var.j = -1;
        zp20Var.k = -1;
        int iA = lopVar.a();
        if (iA < 2 || lopVar.G() != iA) {
            u17Var = f;
        } else {
            if (zp20Var.f == null) {
                sm30.I("VobsubParser", "Skipping SPU (no palette)");
            } else {
                if (zp20Var.d) {
                    int i3 = lopVar.b - 2;
                    lopVar.M(lopVar.G() + i3);
                    while (true) {
                        if (lopVar.a() < 4) {
                            j = j5;
                            c2 = c3;
                            c = c2;
                        } else {
                            int i4 = lopVar.b;
                            int iG = lopVar.G() * 10000;
                            int iG2 = lopVar.G() + i3;
                            c = (iG2 == i4 || iG2 >= lopVar.c) ? c3 : (char) 1;
                            int i5 = c != 0 ? iG2 : lopVar.c;
                            j = j5;
                            char c4 = 1;
                            while (lopVar.b < i5 && c4 != 0) {
                                long j6 = iG;
                                int[] iArr = zp20Var.a;
                                char c5 = c3;
                                int iZ = lopVar.z();
                                if (iZ != 255) {
                                    switch (iZ) {
                                        case 0:
                                            c4 = 1;
                                            break;
                                        case 1:
                                            zp20Var.b = j6;
                                            c4 = 1;
                                            break;
                                        case 2:
                                            zp20Var.c = j6;
                                            c4 = 1;
                                            break;
                                        case 3:
                                            if (lopVar.a() >= 2) {
                                                int iZ2 = lopVar.z();
                                                int iZ3 = lopVar.z();
                                                iArr[3] = zp20.a(iZ2 >> 4, zp20Var.f);
                                                iArr[2] = zp20.a(iZ2 & 15, zp20Var.f);
                                                iArr[1] = zp20.a(iZ3 >> 4, zp20Var.f);
                                                iArr[c5] = zp20.a(iZ3 & 15, zp20Var.f);
                                                zp20Var.e = true;
                                                c4 = 1;
                                            } else {
                                                sm30.I("VobsubParser", "Incomplete color command");
                                                c4 = c5;
                                            }
                                            break;
                                        case 4:
                                            if (lopVar.a() < 2) {
                                                sm30.I("VobsubParser", "Incomplete alpha command");
                                            } else if (zp20Var.e) {
                                                int iZ4 = lopVar.z();
                                                int iZ5 = lopVar.z();
                                                iArr[3] = zp20.c(iArr[3], iZ4 >> 4);
                                                iArr[2] = zp20.c(iArr[2], iZ4 & 15);
                                                iArr[1] = zp20.c(iArr[1], iZ5 >> 4);
                                                iArr[c5] = zp20.c(iArr[c5], iZ5 & 15);
                                                c4 = 1;
                                            } else {
                                                sm30.I("VobsubParser", "Ignoring alpha command before color command");
                                            }
                                            c4 = c5;
                                            break;
                                        case 5:
                                            if (lopVar.a() >= 6) {
                                                int iZ6 = lopVar.z();
                                                int iZ7 = lopVar.z();
                                                int i6 = (iZ6 << 4) | (iZ7 >> 4);
                                                int iZ8 = ((iZ7 & 15) << 8) | lopVar.z();
                                                int iZ9 = lopVar.z();
                                                int iZ10 = lopVar.z();
                                                zp20Var.i = new Rect(i6, (iZ9 << 4) | (iZ10 >> 4), iZ8 + 1, (((iZ10 & 15) << 8) | lopVar.z()) + 1);
                                                c4 = 1;
                                            } else {
                                                sm30.I("VobsubParser", "Incomplete area command");
                                                c4 = c5;
                                            }
                                            break;
                                        case 6:
                                            if (lopVar.a() >= 4) {
                                                zp20Var.j = lopVar.G();
                                                zp20Var.k = lopVar.G();
                                                c4 = 1;
                                            } else {
                                                sm30.I("VobsubParser", "Incomplete offsets command");
                                                c4 = c5;
                                            }
                                            break;
                                        default:
                                            cy3.q(iZ, "Unrecognized command: ", "VobsubParser");
                                            c4 = c5;
                                            break;
                                    }
                                } else {
                                    c4 = c5;
                                }
                                c3 = c5;
                            }
                            c2 = c3;
                            if (c != 0) {
                                lopVar.M(iG2);
                            }
                        }
                        if (c != 0) {
                            j5 = j;
                            c3 = c2;
                        }
                    }
                } else {
                    sm30.I("VobsubParser", "Skipping SPU (no plane)");
                }
                if (zp20Var.f != null || !zp20Var.d || !zp20Var.e || (rect = zp20Var.i) == null || zp20Var.j == -1 || zp20Var.k == -1 || rect.width() < 2 || zp20Var.i.height() < 2) {
                    yz6Var = null;
                } else {
                    Rect rect2 = zp20Var.i;
                    int[] iArr2 = new int[rect2.height() * rect2.width()];
                    xb4 xb4Var = new xb4((byte) 1);
                    lopVar.M(zp20Var.j);
                    xb4Var.l(lopVar);
                    zp20Var.b(xb4Var, true, rect2, iArr2);
                    lopVar.M(zp20Var.k);
                    xb4Var.l(lopVar);
                    zp20Var.b(xb4Var, c2, rect2, iArr2);
                    yz6Var = new yz6(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / zp20Var.h, 0, 0, rect2.left / zp20Var.g, 0, Level.ALL_INT, -3.4028235E38f, rect2.width() / zp20Var.g, rect2.height() / zp20Var.h, false, -16777216, Level.ALL_INT, 0.0f, 0);
                }
                j2 = zp20Var.c;
                if (j2 != j) {
                    j4 = zp20Var.b;
                    if (j4 != j && j2 > j4) {
                        j2 -= j4;
                    }
                    j3 = j2;
                } else {
                    j3 = j;
                }
                if (yz6Var != null) {
                    cqsVarZ = sfg.z(yz6Var);
                } else {
                    ofg ofgVar = sfg.c;
                    cqsVarZ = cqs.f;
                }
                u17Var = new u17(zp20Var.b, j3, cqsVarZ);
            }
            j = -9223372036854775807L;
            c2 = 0;
            if (zp20Var.f != null) {
                yz6Var = null;
            } else {
                yz6Var = null;
            }
            j2 = zp20Var.c;
            if (j2 != j) {
                j4 = zp20Var.b;
                if (j4 != j) {
                    j2 -= j4;
                }
                j3 = j2;
            } else {
                j3 = j;
            }
            if (yz6Var != null) {
                cqsVarZ = sfg.z(yz6Var);
            } else {
                ofg ofgVar2 = sfg.c;
                cqsVarZ = cqs.f;
            }
            u17Var = new u17(zp20Var.b, j3, cqsVarZ);
        }
        q96Var.accept(u17Var);
    }
}
