package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y8x {
    public static final y8x a = new y8x();
    public static final float b;
    public static final float c;

    static {
        y29 y29Var = y29.a;
        b = y29.A;
        c = 6.0f;
    }

    public static k8x b(j8x j8xVar, vfx vfxVar, ufx ufxVar, vfx vfxVar2, xfx xfxVar) {
        int i = x8x.b[j8xVar.ordinal()];
        if (i == 1) {
            return new k8x(vfxVar, ufxVar);
        }
        if (i == 2) {
            return new k8x(vfxVar2, xfxVar);
        }
        if (i == 3) {
            return new k8x(null, xfxVar);
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0107  */
    /* JADX WARN: Code duplicated, block: B:101:0x0109  */
    /* JADX WARN: Code duplicated, block: B:104:0x0114  */
    /* JADX WARN: Code duplicated, block: B:106:0x0117  */
    /* JADX WARN: Code duplicated, block: B:108:0x011f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0121  */
    /* JADX WARN: Code duplicated, block: B:111:0x0131  */
    /* JADX WARN: Code duplicated, block: B:113:0x0135  */
    /* JADX WARN: Code duplicated, block: B:115:0x013b  */
    /* JADX WARN: Code duplicated, block: B:116:0x013e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0157  */
    /* JADX WARN: Code duplicated, block: B:121:0x0167  */
    /* JADX WARN: Code duplicated, block: B:123:0x016f  */
    /* JADX WARN: Code duplicated, block: B:124:0x017f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0187  */
    /* JADX WARN: Code duplicated, block: B:127:0x0197  */
    /* JADX WARN: Code duplicated, block: B:129:0x019f  */
    /* JADX WARN: Code duplicated, block: B:130:0x01af  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:148:0x0202 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x0204  */
    /* JADX WARN: Code duplicated, block: B:150:0x020e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0212  */
    /* JADX WARN: Code duplicated, block: B:153:0x021e  */
    /* JADX WARN: Code duplicated, block: B:154:0x022a  */
    /* JADX WARN: Code duplicated, block: B:156:0x022e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0298  */
    /* JADX WARN: Code duplicated, block: B:160:0x029b  */
    /* JADX WARN: Code duplicated, block: B:162:0x029f  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:166:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:169:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:171:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:172:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:174:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:175:0x02be  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:180:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:181:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:184:0x0318  */
    /* JADX WARN: Code duplicated, block: B:185:0x032a  */
    /* JADX WARN: Code duplicated, block: B:187:0x0337  */
    /* JADX WARN: Code duplicated, block: B:188:0x033a  */
    /* JADX WARN: Code duplicated, block: B:191:0x037b  */
    /* JADX WARN: Code duplicated, block: B:193:0x037f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0383  */
    /* JADX WARN: Code duplicated, block: B:198:0x0391  */
    /* JADX WARN: Code duplicated, block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:97:0x0100  */
    /* JADX WARN: Code duplicated, block: B:98:0x0103  */
    public final void a(final cpy cpyVar, final w8x w8xVar, o7l o7lVar, j8x j8xVar, final m8x m8xVar, x8g x8gVar, boolean z, rk5 rk5Var, final int i, final int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        int iOrdinal;
        int i5;
        int i6;
        x8g x8gVar2;
        int i7;
        int i8;
        int i9;
        boolean z2;
        int i10;
        boolean z3;
        final j8x j8xVar2;
        final boolean z4;
        final o7l o7lVar3;
        final x8g x8gVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        j8x j8xVar3;
        boolean z5;
        boolean z6;
        int i11;
        n8x n8xVar;
        float f;
        k8x k8xVar;
        int i12;
        int i13;
        ufx ufxVar;
        m8g m8gVar;
        int i14;
        String str;
        vuh vuhVar;
        ufx ufxVar2;
        x8g x8gVar4;
        float f2;
        int i15;
        int i16;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(437955871);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(w8xVar) ? 32 : 16;
        }
        int i17 = i2 & 4;
        if (i17 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (j8xVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = j8xVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (wceVar.f(m8xVar != null ? m8xVar.ordinal() : -1)) {
                    i16 = 16384;
                } else {
                    i16 = 8192;
                }
                i3 |= i16;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    x8gVar2 = x8gVar;
                    if (wceVar.h(x8gVar2)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i7;
                }
                i8 = 1572864 | i3;
                i9 = i2 & 128;
                if (i9 != 0) {
                    if ((12582912 & i) == 0) {
                        z2 = z;
                        if (wceVar.i(z2)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i8 |= i10;
                    }
                    if ((100663296 & i) != 0) {
                        if (wceVar.h(this)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i8 |= i15;
                    }
                    if ((38347923 & i8) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (wceVar.t0(i8 & 1, z3)) {
                        if (i17 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            j8xVar3 = j8x.Strong;
                        } else {
                            j8xVar3 = j8xVar;
                        }
                        if (i6 != 0) {
                            x8gVar2 = null;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (x8gVar2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        i11 = x8x.a[m8xVar.ordinal()];
                        if (i11 != 1) {
                            if (z6) {
                                f = y29.C;
                            } else {
                                f = 10.0f;
                            }
                            float f3 = y29.C;
                            n8xVar = new n8x(new cso(f, f3, 10.0f, f3), viy.Size100, y29.l, 32.0f);
                        } else {
                            if (i11 == 2) {
                                k530.a();
                                return;
                            }
                            if (z6) {
                                f2 = 2.0f;
                            } else {
                                f2 = 4.0f;
                            }
                            n8xVar = new n8x(new cso(f2, 2.0f, 4.0f, 2.0f), viy.Size50, c, 18.0f);
                        }
                        if (w8xVar.equals(t8x.a)) {
                            mx8 mx8Var = zfx.a;
                            k8xVar = b(j8xVar3, hy8.d, m29.d, iy8.d, d29.d);
                        } else if (w8xVar.equals(v8x.a)) {
                            mx8 mx8Var2 = zfx.a;
                            k8xVar = b(j8xVar3, ty8.d, m29.d, uy8.d, q29.d);
                        } else if (w8xVar.equals(p8x.a)) {
                            mx8 mx8Var3 = zfx.a;
                            k8xVar = b(j8xVar3, by8.d, b29.d, cy8.d, z19.d);
                        } else if (w8xVar.equals(r8x.a)) {
                            mx8 mx8Var4 = zfx.a;
                            k8xVar = b(j8xVar3, ky8.d, m29.d, ly8.d, e29.d);
                        } else if (w8xVar.equals(u8x.a)) {
                            i13 = x8x.b[j8xVar3.ordinal()];
                            if (i13 != 1) {
                                mx8 mx8Var5 = zfx.a;
                                k8xVar = new k8x(py8.d, l29.d);
                            } else if (i13 != 2) {
                                mx8 mx8Var6 = zfx.a;
                                k8xVar = new k8x(ry8.d, o29.d);
                            } else if (i13 == 3) {
                                k530.a();
                                return;
                            } else {
                                mx8 mx8Var7 = zfx.a;
                                k8xVar = new k8x(null, o29.d);
                            }
                        } else if (w8xVar.equals(s8x.a)) {
                            i12 = x8x.b[j8xVar3.ordinal()];
                            if (i12 != 1) {
                                mx8 mx8Var8 = zfx.a;
                                k8xVar = new k8x(my8.d, m29.d);
                            } else if (i12 != 2) {
                                mx8 mx8Var9 = zfx.a;
                                k8xVar = new k8x(w19.d, f29.d);
                            } else if (i12 == 3) {
                                k530.a();
                                return;
                            } else {
                                mx8 mx8Var10 = zfx.a;
                                k8xVar = new k8x(null, l29.d);
                            }
                        } else if (w8xVar instanceof q8x) {
                            k530.a();
                            return;
                        } else {
                            q8x q8xVar = (q8x) w8xVar;
                            k8xVar = new k8x(q8xVar.a, q8xVar.b);
                        }
                        ufx ufxVar3 = k8xVar.a;
                        ufxVar = k8xVar.b;
                        m8gVar = m8g.ExtraSmall;
                        yiy yiyVar = n8xVar.b;
                        cso csoVar = n8xVar.a;
                        float f4 = n8xVar.c;
                        float f5 = n8xVar.d;
                        l8x l8xVar = new l8x(ufxVar3, ufxVar, yiyVar, csoVar, m8gVar, f4, f5);
                        ja3 ja3Var = jy9.m;
                        i14 = i8;
                        j42 j42Var = new j42(b, true, new b31((byte) 25));
                        o7l o7lVarW = e78.w(ut3.E0(phw.b(e78.p(o7lVar4, new x4u(l8xVar, (byte) 11)), 0.0f, f5, 1), csoVar));
                        int i18 = i14 & 14;
                        String strC = cpyVar.c(wceVar, i18);
                        if (w8xVar instanceof p8x) {
                            str = "statusbadge-caution";
                        } else if (w8xVar instanceof q8x) {
                            str = "statusbadge-custom";
                        } else if (w8xVar instanceof r8x) {
                            str = "statusbadge-info";
                        } else if (w8xVar instanceof s8x) {
                            str = "statusbadge-inverse";
                        } else if (w8xVar instanceof t8x) {
                            str = "statusbadge-negative";
                        } else if (w8xVar instanceof u8x) {
                            str = "statusbadge-neutral";
                        } else {
                            if (w8xVar instanceof v8x) {
                                k530.a();
                                return;
                            }
                            str = "statusbadge-positive";
                        }
                        o7l o7lVarB = u2j.B(o7lVarW, new o8x(strC, str, j8xVar3.name()), wceVar, 0);
                        idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
                        int iHashCode = Long.hashCode(wceVar.T);
                        q2q q2qVarP = wceVar.p();
                        o7l o7lVarF = e78.F(wceVar, o7lVarB);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, iduVarA, ik5.g);
                        h7z.f(wceVar, q2qVarP, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF, ik5.d);
                        if (x8gVar2 == null) {
                            wceVar.F0(-2071241928);
                            wceVar.w(false);
                            x8gVar4 = x8gVar2;
                        } else {
                            wceVar.F0(-2071241927);
                            ofj ofjVar = ofj.p;
                            if (z5) {
                                ufxVar2 = ufxVar;
                            } else {
                                ufxVar2 = null;
                            }
                            x8g x8gVar5 = x8gVar2;
                            ofjVar.o(x8gVar5, null, null, m8gVar, ufxVar2, wceVar, (i14 >> 15) & SyslogConstants.LOG_ALERT, 4);
                            x8gVar4 = x8gVar5;
                            wceVar.w(false);
                        }
                        vlf.u.t(cpyVar, yiyVar, null, false, null, null, null, ufxVar, null, null, 2, 1, null, 0, wceVar, i18, 432, 26364);
                        wceVar = wceVar;
                        wceVar.w(true);
                        z4 = z5;
                        j8xVar2 = j8xVar3;
                        x8gVar3 = x8gVar4;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        j8xVar2 = j8xVar;
                        z4 = z2;
                        o7lVar3 = o7lVar2;
                        x8gVar3 = x8gVar2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: i8x
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                this.b.a(cpyVar, w8xVar, o7lVar3, j8xVar2, m8xVar, x8gVar3, z4, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i8 = 14155776 | i3;
                z2 = z;
                if ((100663296 & i) != 0) {
                    if (wceVar.h(this)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i8 |= i15;
                }
                if ((38347923 & i8) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i8 & 1, z3)) {
                    if (i17 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        j8xVar3 = j8x.Strong;
                    } else {
                        j8xVar3 = j8xVar;
                    }
                    if (i6 != 0) {
                        x8gVar2 = null;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (x8gVar2 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    i11 = x8x.a[m8xVar.ordinal()];
                    if (i11 != 1) {
                        if (z6) {
                            f = y29.C;
                        } else {
                            f = 10.0f;
                        }
                        float f6 = y29.C;
                        n8xVar = new n8x(new cso(f, f6, 10.0f, f6), viy.Size100, y29.l, 32.0f);
                    } else {
                        if (i11 == 2) {
                            k530.a();
                            return;
                        }
                        if (z6) {
                            f2 = 2.0f;
                        } else {
                            f2 = 4.0f;
                        }
                        n8xVar = new n8x(new cso(f2, 2.0f, 4.0f, 2.0f), viy.Size50, c, 18.0f);
                    }
                    if (w8xVar.equals(t8x.a)) {
                        mx8 mx8Var11 = zfx.a;
                        k8xVar = b(j8xVar3, hy8.d, m29.d, iy8.d, d29.d);
                    } else if (w8xVar.equals(v8x.a)) {
                        mx8 mx8Var12 = zfx.a;
                        k8xVar = b(j8xVar3, ty8.d, m29.d, uy8.d, q29.d);
                    } else if (w8xVar.equals(p8x.a)) {
                        mx8 mx8Var13 = zfx.a;
                        k8xVar = b(j8xVar3, by8.d, b29.d, cy8.d, z19.d);
                    } else if (w8xVar.equals(r8x.a)) {
                        mx8 mx8Var14 = zfx.a;
                        k8xVar = b(j8xVar3, ky8.d, m29.d, ly8.d, e29.d);
                    } else if (w8xVar.equals(u8x.a)) {
                        i13 = x8x.b[j8xVar3.ordinal()];
                        if (i13 != 1) {
                            mx8 mx8Var15 = zfx.a;
                            k8xVar = new k8x(py8.d, l29.d);
                        } else if (i13 != 2) {
                            mx8 mx8Var16 = zfx.a;
                            k8xVar = new k8x(ry8.d, o29.d);
                        } else if (i13 == 3) {
                            k530.a();
                            return;
                        } else {
                            mx8 mx8Var17 = zfx.a;
                            k8xVar = new k8x(null, o29.d);
                        }
                    } else if (w8xVar.equals(s8x.a)) {
                        i12 = x8x.b[j8xVar3.ordinal()];
                        if (i12 != 1) {
                            mx8 mx8Var18 = zfx.a;
                            k8xVar = new k8x(my8.d, m29.d);
                        } else if (i12 != 2) {
                            mx8 mx8Var19 = zfx.a;
                            k8xVar = new k8x(w19.d, f29.d);
                        } else if (i12 == 3) {
                            k530.a();
                            return;
                        } else {
                            mx8 mx8Var110 = zfx.a;
                            k8xVar = new k8x(null, l29.d);
                        }
                    } else if (w8xVar instanceof q8x) {
                        k530.a();
                        return;
                    } else {
                        q8x q8xVar2 = (q8x) w8xVar;
                        k8xVar = new k8x(q8xVar2.a, q8xVar2.b);
                    }
                    ufx ufxVar4 = k8xVar.a;
                    ufxVar = k8xVar.b;
                    m8gVar = m8g.ExtraSmall;
                    yiy yiyVar2 = n8xVar.b;
                    cso csoVar2 = n8xVar.a;
                    float f7 = n8xVar.c;
                    float f8 = n8xVar.d;
                    l8x l8xVar2 = new l8x(ufxVar4, ufxVar, yiyVar2, csoVar2, m8gVar, f7, f8);
                    ja3 ja3Var2 = jy9.m;
                    i14 = i8;
                    j42 j42Var2 = new j42(b, true, new b31((byte) 25));
                    o7l o7lVarW2 = e78.w(ut3.E0(phw.b(e78.p(o7lVar4, new x4u(l8xVar2, (byte) 11)), 0.0f, f8, 1), csoVar2));
                    int i19 = i14 & 14;
                    String strC2 = cpyVar.c(wceVar, i19);
                    if (w8xVar instanceof p8x) {
                        str = "statusbadge-caution";
                    } else if (w8xVar instanceof q8x) {
                        str = "statusbadge-custom";
                    } else if (w8xVar instanceof r8x) {
                        str = "statusbadge-info";
                    } else if (w8xVar instanceof s8x) {
                        str = "statusbadge-inverse";
                    } else if (w8xVar instanceof t8x) {
                        str = "statusbadge-negative";
                    } else if (w8xVar instanceof u8x) {
                        str = "statusbadge-neutral";
                    } else {
                        if (w8xVar instanceof v8x) {
                            k530.a();
                            return;
                        }
                        str = "statusbadge-positive";
                    }
                    o7l o7lVarB2 = u2j.B(o7lVarW2, new o8x(strC2, str, j8xVar3.name()), wceVar, 0);
                    idu iduVarA2 = hdu.a(j42Var2, ja3Var2, wceVar, 48);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarB2);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA2, ik5.g);
                    h7z.f(wceVar, q2qVarP2, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF2, ik5.d);
                    if (x8gVar2 == null) {
                        wceVar.F0(-2071241928);
                        wceVar.w(false);
                        x8gVar4 = x8gVar2;
                    } else {
                        wceVar.F0(-2071241927);
                        ofj ofjVar2 = ofj.p;
                        if (z5) {
                            ufxVar2 = ufxVar;
                        } else {
                            ufxVar2 = null;
                        }
                        x8g x8gVar6 = x8gVar2;
                        ofjVar2.o(x8gVar6, null, null, m8gVar, ufxVar2, wceVar, (i14 >> 15) & SyslogConstants.LOG_ALERT, 4);
                        x8gVar4 = x8gVar6;
                        wceVar.w(false);
                    }
                    vlf.u.t(cpyVar, yiyVar2, null, false, null, null, null, ufxVar, null, null, 2, 1, null, 0, wceVar, i19, 432, 26364);
                    wceVar = wceVar;
                    wceVar.w(true);
                    z4 = z5;
                    j8xVar2 = j8xVar3;
                    x8gVar3 = x8gVar4;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    j8xVar2 = j8xVar;
                    z4 = z2;
                    o7lVar3 = o7lVar2;
                    x8gVar3 = x8gVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: i8x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.a(cpyVar, w8xVar, o7lVar3, j8xVar2, m8xVar, x8gVar3, z4, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            x8gVar2 = x8gVar;
            i8 = 1572864 | i3;
            i9 = i2 & 128;
            if (i9 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i8 |= i10;
                }
                if ((100663296 & i) != 0) {
                    if (wceVar.h(this)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i8 |= i15;
                }
                if ((38347923 & i8) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i8 & 1, z3)) {
                    if (i17 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        j8xVar3 = j8x.Strong;
                    } else {
                        j8xVar3 = j8xVar;
                    }
                    if (i6 != 0) {
                        x8gVar2 = null;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (x8gVar2 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    i11 = x8x.a[m8xVar.ordinal()];
                    if (i11 != 1) {
                        if (z6) {
                            f = y29.C;
                        } else {
                            f = 10.0f;
                        }
                        float f9 = y29.C;
                        n8xVar = new n8x(new cso(f, f9, 10.0f, f9), viy.Size100, y29.l, 32.0f);
                    } else {
                        if (i11 == 2) {
                            k530.a();
                            return;
                        }
                        if (z6) {
                            f2 = 2.0f;
                        } else {
                            f2 = 4.0f;
                        }
                        n8xVar = new n8x(new cso(f2, 2.0f, 4.0f, 2.0f), viy.Size50, c, 18.0f);
                    }
                    if (w8xVar.equals(t8x.a)) {
                        mx8 mx8Var111 = zfx.a;
                        k8xVar = b(j8xVar3, hy8.d, m29.d, iy8.d, d29.d);
                    } else if (w8xVar.equals(v8x.a)) {
                        mx8 mx8Var112 = zfx.a;
                        k8xVar = b(j8xVar3, ty8.d, m29.d, uy8.d, q29.d);
                    } else if (w8xVar.equals(p8x.a)) {
                        mx8 mx8Var113 = zfx.a;
                        k8xVar = b(j8xVar3, by8.d, b29.d, cy8.d, z19.d);
                    } else if (w8xVar.equals(r8x.a)) {
                        mx8 mx8Var114 = zfx.a;
                        k8xVar = b(j8xVar3, ky8.d, m29.d, ly8.d, e29.d);
                    } else if (w8xVar.equals(u8x.a)) {
                        i13 = x8x.b[j8xVar3.ordinal()];
                        if (i13 != 1) {
                            mx8 mx8Var115 = zfx.a;
                            k8xVar = new k8x(py8.d, l29.d);
                        } else if (i13 != 2) {
                            mx8 mx8Var116 = zfx.a;
                            k8xVar = new k8x(ry8.d, o29.d);
                        } else if (i13 == 3) {
                            k530.a();
                            return;
                        } else {
                            mx8 mx8Var117 = zfx.a;
                            k8xVar = new k8x(null, o29.d);
                        }
                    } else if (w8xVar.equals(s8x.a)) {
                        i12 = x8x.b[j8xVar3.ordinal()];
                        if (i12 != 1) {
                            mx8 mx8Var118 = zfx.a;
                            k8xVar = new k8x(my8.d, m29.d);
                        } else if (i12 != 2) {
                            mx8 mx8Var119 = zfx.a;
                            k8xVar = new k8x(w19.d, f29.d);
                        } else if (i12 == 3) {
                            k530.a();
                            return;
                        } else {
                            mx8 mx8Var1110 = zfx.a;
                            k8xVar = new k8x(null, l29.d);
                        }
                    } else if (w8xVar instanceof q8x) {
                        k530.a();
                        return;
                    } else {
                        q8x q8xVar3 = (q8x) w8xVar;
                        k8xVar = new k8x(q8xVar3.a, q8xVar3.b);
                    }
                    ufx ufxVar5 = k8xVar.a;
                    ufxVar = k8xVar.b;
                    m8gVar = m8g.ExtraSmall;
                    yiy yiyVar3 = n8xVar.b;
                    cso csoVar3 = n8xVar.a;
                    float f10 = n8xVar.c;
                    float f11 = n8xVar.d;
                    l8x l8xVar3 = new l8x(ufxVar5, ufxVar, yiyVar3, csoVar3, m8gVar, f10, f11);
                    ja3 ja3Var3 = jy9.m;
                    i14 = i8;
                    j42 j42Var3 = new j42(b, true, new b31((byte) 25));
                    o7l o7lVarW3 = e78.w(ut3.E0(phw.b(e78.p(o7lVar4, new x4u(l8xVar3, (byte) 11)), 0.0f, f11, 1), csoVar3));
                    int i110 = i14 & 14;
                    String strC3 = cpyVar.c(wceVar, i110);
                    if (w8xVar instanceof p8x) {
                        str = "statusbadge-caution";
                    } else if (w8xVar instanceof q8x) {
                        str = "statusbadge-custom";
                    } else if (w8xVar instanceof r8x) {
                        str = "statusbadge-info";
                    } else if (w8xVar instanceof s8x) {
                        str = "statusbadge-inverse";
                    } else if (w8xVar instanceof t8x) {
                        str = "statusbadge-negative";
                    } else if (w8xVar instanceof u8x) {
                        str = "statusbadge-neutral";
                    } else {
                        if (w8xVar instanceof v8x) {
                            k530.a();
                            return;
                        }
                        str = "statusbadge-positive";
                    }
                    o7l o7lVarB3 = u2j.B(o7lVarW3, new o8x(strC3, str, j8xVar3.name()), wceVar, 0);
                    idu iduVarA3 = hdu.a(j42Var3, ja3Var3, wceVar, 48);
                    int iHashCode3 = Long.hashCode(wceVar.T);
                    q2q q2qVarP3 = wceVar.p();
                    o7l o7lVarF3 = e78.F(wceVar, o7lVarB3);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA3, ik5.g);
                    h7z.f(wceVar, q2qVarP3, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF3, ik5.d);
                    if (x8gVar2 == null) {
                        wceVar.F0(-2071241928);
                        wceVar.w(false);
                        x8gVar4 = x8gVar2;
                    } else {
                        wceVar.F0(-2071241927);
                        ofj ofjVar3 = ofj.p;
                        if (z5) {
                            ufxVar2 = ufxVar;
                        } else {
                            ufxVar2 = null;
                        }
                        x8g x8gVar7 = x8gVar2;
                        ofjVar3.o(x8gVar7, null, null, m8gVar, ufxVar2, wceVar, (i14 >> 15) & SyslogConstants.LOG_ALERT, 4);
                        x8gVar4 = x8gVar7;
                        wceVar.w(false);
                    }
                    vlf.u.t(cpyVar, yiyVar3, null, false, null, null, null, ufxVar, null, null, 2, 1, null, 0, wceVar, i110, 432, 26364);
                    wceVar = wceVar;
                    wceVar.w(true);
                    z4 = z5;
                    j8xVar2 = j8xVar3;
                    x8gVar3 = x8gVar4;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    j8xVar2 = j8xVar;
                    z4 = z2;
                    o7lVar3 = o7lVar2;
                    x8gVar3 = x8gVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: i8x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.a(cpyVar, w8xVar, o7lVar3, j8xVar2, m8xVar, x8gVar3, z4, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i8 = 14155776 | i3;
            z2 = z;
            if ((100663296 & i) != 0) {
                if (wceVar.h(this)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i8 |= i15;
            }
            if ((38347923 & i8) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i8 & 1, z3)) {
                if (i17 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    j8xVar3 = j8x.Strong;
                } else {
                    j8xVar3 = j8xVar;
                }
                if (i6 != 0) {
                    x8gVar2 = null;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (x8gVar2 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                i11 = x8x.a[m8xVar.ordinal()];
                if (i11 != 1) {
                    if (z6) {
                        f = y29.C;
                    } else {
                        f = 10.0f;
                    }
                    float f12 = y29.C;
                    n8xVar = new n8x(new cso(f, f12, 10.0f, f12), viy.Size100, y29.l, 32.0f);
                } else {
                    if (i11 == 2) {
                        k530.a();
                        return;
                    }
                    if (z6) {
                        f2 = 2.0f;
                    } else {
                        f2 = 4.0f;
                    }
                    n8xVar = new n8x(new cso(f2, 2.0f, 4.0f, 2.0f), viy.Size50, c, 18.0f);
                }
                if (w8xVar.equals(t8x.a)) {
                    mx8 mx8Var1111 = zfx.a;
                    k8xVar = b(j8xVar3, hy8.d, m29.d, iy8.d, d29.d);
                } else if (w8xVar.equals(v8x.a)) {
                    mx8 mx8Var1112 = zfx.a;
                    k8xVar = b(j8xVar3, ty8.d, m29.d, uy8.d, q29.d);
                } else if (w8xVar.equals(p8x.a)) {
                    mx8 mx8Var1113 = zfx.a;
                    k8xVar = b(j8xVar3, by8.d, b29.d, cy8.d, z19.d);
                } else if (w8xVar.equals(r8x.a)) {
                    mx8 mx8Var1114 = zfx.a;
                    k8xVar = b(j8xVar3, ky8.d, m29.d, ly8.d, e29.d);
                } else if (w8xVar.equals(u8x.a)) {
                    i13 = x8x.b[j8xVar3.ordinal()];
                    if (i13 != 1) {
                        mx8 mx8Var1115 = zfx.a;
                        k8xVar = new k8x(py8.d, l29.d);
                    } else if (i13 != 2) {
                        mx8 mx8Var1116 = zfx.a;
                        k8xVar = new k8x(ry8.d, o29.d);
                    } else if (i13 == 3) {
                        k530.a();
                        return;
                    } else {
                        mx8 mx8Var1117 = zfx.a;
                        k8xVar = new k8x(null, o29.d);
                    }
                } else if (w8xVar.equals(s8x.a)) {
                    i12 = x8x.b[j8xVar3.ordinal()];
                    if (i12 != 1) {
                        mx8 mx8Var1118 = zfx.a;
                        k8xVar = new k8x(my8.d, m29.d);
                    } else if (i12 != 2) {
                        mx8 mx8Var1119 = zfx.a;
                        k8xVar = new k8x(w19.d, f29.d);
                    } else if (i12 == 3) {
                        k530.a();
                        return;
                    } else {
                        mx8 mx8Var11110 = zfx.a;
                        k8xVar = new k8x(null, l29.d);
                    }
                } else if (w8xVar instanceof q8x) {
                    k530.a();
                    return;
                } else {
                    q8x q8xVar4 = (q8x) w8xVar;
                    k8xVar = new k8x(q8xVar4.a, q8xVar4.b);
                }
                ufx ufxVar6 = k8xVar.a;
                ufxVar = k8xVar.b;
                m8gVar = m8g.ExtraSmall;
                yiy yiyVar4 = n8xVar.b;
                cso csoVar4 = n8xVar.a;
                float f13 = n8xVar.c;
                float f14 = n8xVar.d;
                l8x l8xVar4 = new l8x(ufxVar6, ufxVar, yiyVar4, csoVar4, m8gVar, f13, f14);
                ja3 ja3Var4 = jy9.m;
                i14 = i8;
                j42 j42Var4 = new j42(b, true, new b31((byte) 25));
                o7l o7lVarW4 = e78.w(ut3.E0(phw.b(e78.p(o7lVar4, new x4u(l8xVar4, (byte) 11)), 0.0f, f14, 1), csoVar4));
                int i111 = i14 & 14;
                String strC4 = cpyVar.c(wceVar, i111);
                if (w8xVar instanceof p8x) {
                    str = "statusbadge-caution";
                } else if (w8xVar instanceof q8x) {
                    str = "statusbadge-custom";
                } else if (w8xVar instanceof r8x) {
                    str = "statusbadge-info";
                } else if (w8xVar instanceof s8x) {
                    str = "statusbadge-inverse";
                } else if (w8xVar instanceof t8x) {
                    str = "statusbadge-negative";
                } else if (w8xVar instanceof u8x) {
                    str = "statusbadge-neutral";
                } else {
                    if (w8xVar instanceof v8x) {
                        k530.a();
                        return;
                    }
                    str = "statusbadge-positive";
                }
                o7l o7lVarB4 = u2j.B(o7lVarW4, new o8x(strC4, str, j8xVar3.name()), wceVar, 0);
                idu iduVarA4 = hdu.a(j42Var4, ja3Var4, wceVar, 48);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarB4);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA4, ik5.g);
                h7z.f(wceVar, q2qVarP4, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF4, ik5.d);
                if (x8gVar2 == null) {
                    wceVar.F0(-2071241928);
                    wceVar.w(false);
                    x8gVar4 = x8gVar2;
                } else {
                    wceVar.F0(-2071241927);
                    ofj ofjVar4 = ofj.p;
                    if (z5) {
                        ufxVar2 = ufxVar;
                    } else {
                        ufxVar2 = null;
                    }
                    x8g x8gVar8 = x8gVar2;
                    ofjVar4.o(x8gVar8, null, null, m8gVar, ufxVar2, wceVar, (i14 >> 15) & SyslogConstants.LOG_ALERT, 4);
                    x8gVar4 = x8gVar8;
                    wceVar.w(false);
                }
                vlf.u.t(cpyVar, yiyVar4, null, false, null, null, null, ufxVar, null, null, 2, 1, null, 0, wceVar, i111, 432, 26364);
                wceVar = wceVar;
                wceVar.w(true);
                z4 = z5;
                j8xVar2 = j8xVar3;
                x8gVar3 = x8gVar4;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                j8xVar2 = j8xVar;
                z4 = z2;
                o7lVar3 = o7lVar2;
                x8gVar3 = x8gVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: i8x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.a(cpyVar, w8xVar, o7lVar3, j8xVar2, m8xVar, x8gVar3, z4, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (j8xVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = j8xVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i & 24576) == 0) {
            if (wceVar.f(m8xVar != null ? m8xVar.ordinal() : -1)) {
                i16 = 16384;
            } else {
                i16 = 8192;
            }
            i3 |= i16;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                x8gVar2 = x8gVar;
                if (wceVar.h(x8gVar2)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i7;
            }
            i8 = 1572864 | i3;
            i9 = i2 & 128;
            if (i9 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i8 |= i10;
                }
                if ((100663296 & i) != 0) {
                    if (wceVar.h(this)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i8 |= i15;
                }
                if ((38347923 & i8) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i8 & 1, z3)) {
                    if (i17 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        j8xVar3 = j8x.Strong;
                    } else {
                        j8xVar3 = j8xVar;
                    }
                    if (i6 != 0) {
                        x8gVar2 = null;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (x8gVar2 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    i11 = x8x.a[m8xVar.ordinal()];
                    if (i11 != 1) {
                        if (z6) {
                            f = y29.C;
                        } else {
                            f = 10.0f;
                        }
                        float f15 = y29.C;
                        n8xVar = new n8x(new cso(f, f15, 10.0f, f15), viy.Size100, y29.l, 32.0f);
                    } else {
                        if (i11 == 2) {
                            k530.a();
                            return;
                        }
                        if (z6) {
                            f2 = 2.0f;
                        } else {
                            f2 = 4.0f;
                        }
                        n8xVar = new n8x(new cso(f2, 2.0f, 4.0f, 2.0f), viy.Size50, c, 18.0f);
                    }
                    if (w8xVar.equals(t8x.a)) {
                        mx8 mx8Var11111 = zfx.a;
                        k8xVar = b(j8xVar3, hy8.d, m29.d, iy8.d, d29.d);
                    } else if (w8xVar.equals(v8x.a)) {
                        mx8 mx8Var11112 = zfx.a;
                        k8xVar = b(j8xVar3, ty8.d, m29.d, uy8.d, q29.d);
                    } else if (w8xVar.equals(p8x.a)) {
                        mx8 mx8Var11113 = zfx.a;
                        k8xVar = b(j8xVar3, by8.d, b29.d, cy8.d, z19.d);
                    } else if (w8xVar.equals(r8x.a)) {
                        mx8 mx8Var11114 = zfx.a;
                        k8xVar = b(j8xVar3, ky8.d, m29.d, ly8.d, e29.d);
                    } else if (w8xVar.equals(u8x.a)) {
                        i13 = x8x.b[j8xVar3.ordinal()];
                        if (i13 != 1) {
                            mx8 mx8Var11115 = zfx.a;
                            k8xVar = new k8x(py8.d, l29.d);
                        } else if (i13 != 2) {
                            mx8 mx8Var11116 = zfx.a;
                            k8xVar = new k8x(ry8.d, o29.d);
                        } else if (i13 == 3) {
                            k530.a();
                            return;
                        } else {
                            mx8 mx8Var11117 = zfx.a;
                            k8xVar = new k8x(null, o29.d);
                        }
                    } else if (w8xVar.equals(s8x.a)) {
                        i12 = x8x.b[j8xVar3.ordinal()];
                        if (i12 != 1) {
                            mx8 mx8Var11118 = zfx.a;
                            k8xVar = new k8x(my8.d, m29.d);
                        } else if (i12 != 2) {
                            mx8 mx8Var11119 = zfx.a;
                            k8xVar = new k8x(w19.d, f29.d);
                        } else if (i12 == 3) {
                            k530.a();
                            return;
                        } else {
                            mx8 mx8Var111110 = zfx.a;
                            k8xVar = new k8x(null, l29.d);
                        }
                    } else if (w8xVar instanceof q8x) {
                        k530.a();
                        return;
                    } else {
                        q8x q8xVar5 = (q8x) w8xVar;
                        k8xVar = new k8x(q8xVar5.a, q8xVar5.b);
                    }
                    ufx ufxVar7 = k8xVar.a;
                    ufxVar = k8xVar.b;
                    m8gVar = m8g.ExtraSmall;
                    yiy yiyVar5 = n8xVar.b;
                    cso csoVar5 = n8xVar.a;
                    float f16 = n8xVar.c;
                    float f17 = n8xVar.d;
                    l8x l8xVar5 = new l8x(ufxVar7, ufxVar, yiyVar5, csoVar5, m8gVar, f16, f17);
                    ja3 ja3Var5 = jy9.m;
                    i14 = i8;
                    j42 j42Var5 = new j42(b, true, new b31((byte) 25));
                    o7l o7lVarW5 = e78.w(ut3.E0(phw.b(e78.p(o7lVar4, new x4u(l8xVar5, (byte) 11)), 0.0f, f17, 1), csoVar5));
                    int i112 = i14 & 14;
                    String strC5 = cpyVar.c(wceVar, i112);
                    if (w8xVar instanceof p8x) {
                        str = "statusbadge-caution";
                    } else if (w8xVar instanceof q8x) {
                        str = "statusbadge-custom";
                    } else if (w8xVar instanceof r8x) {
                        str = "statusbadge-info";
                    } else if (w8xVar instanceof s8x) {
                        str = "statusbadge-inverse";
                    } else if (w8xVar instanceof t8x) {
                        str = "statusbadge-negative";
                    } else if (w8xVar instanceof u8x) {
                        str = "statusbadge-neutral";
                    } else {
                        if (w8xVar instanceof v8x) {
                            k530.a();
                            return;
                        }
                        str = "statusbadge-positive";
                    }
                    o7l o7lVarB5 = u2j.B(o7lVarW5, new o8x(strC5, str, j8xVar3.name()), wceVar, 0);
                    idu iduVarA5 = hdu.a(j42Var5, ja3Var5, wceVar, 48);
                    int iHashCode5 = Long.hashCode(wceVar.T);
                    q2q q2qVarP5 = wceVar.p();
                    o7l o7lVarF5 = e78.F(wceVar, o7lVarB5);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA5, ik5.g);
                    h7z.f(wceVar, q2qVarP5, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF5, ik5.d);
                    if (x8gVar2 == null) {
                        wceVar.F0(-2071241928);
                        wceVar.w(false);
                        x8gVar4 = x8gVar2;
                    } else {
                        wceVar.F0(-2071241927);
                        ofj ofjVar5 = ofj.p;
                        if (z5) {
                            ufxVar2 = ufxVar;
                        } else {
                            ufxVar2 = null;
                        }
                        x8g x8gVar9 = x8gVar2;
                        ofjVar5.o(x8gVar9, null, null, m8gVar, ufxVar2, wceVar, (i14 >> 15) & SyslogConstants.LOG_ALERT, 4);
                        x8gVar4 = x8gVar9;
                        wceVar.w(false);
                    }
                    vlf.u.t(cpyVar, yiyVar5, null, false, null, null, null, ufxVar, null, null, 2, 1, null, 0, wceVar, i112, 432, 26364);
                    wceVar = wceVar;
                    wceVar.w(true);
                    z4 = z5;
                    j8xVar2 = j8xVar3;
                    x8gVar3 = x8gVar4;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    j8xVar2 = j8xVar;
                    z4 = z2;
                    o7lVar3 = o7lVar2;
                    x8gVar3 = x8gVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: i8x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.a(cpyVar, w8xVar, o7lVar3, j8xVar2, m8xVar, x8gVar3, z4, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i8 = 14155776 | i3;
            z2 = z;
            if ((100663296 & i) != 0) {
                if (wceVar.h(this)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i8 |= i15;
            }
            if ((38347923 & i8) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i8 & 1, z3)) {
                if (i17 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    j8xVar3 = j8x.Strong;
                } else {
                    j8xVar3 = j8xVar;
                }
                if (i6 != 0) {
                    x8gVar2 = null;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (x8gVar2 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                i11 = x8x.a[m8xVar.ordinal()];
                if (i11 != 1) {
                    if (z6) {
                        f = y29.C;
                    } else {
                        f = 10.0f;
                    }
                    float f18 = y29.C;
                    n8xVar = new n8x(new cso(f, f18, 10.0f, f18), viy.Size100, y29.l, 32.0f);
                } else {
                    if (i11 == 2) {
                        k530.a();
                        return;
                    }
                    if (z6) {
                        f2 = 2.0f;
                    } else {
                        f2 = 4.0f;
                    }
                    n8xVar = new n8x(new cso(f2, 2.0f, 4.0f, 2.0f), viy.Size50, c, 18.0f);
                }
                if (w8xVar.equals(t8x.a)) {
                    mx8 mx8Var111111 = zfx.a;
                    k8xVar = b(j8xVar3, hy8.d, m29.d, iy8.d, d29.d);
                } else if (w8xVar.equals(v8x.a)) {
                    mx8 mx8Var111112 = zfx.a;
                    k8xVar = b(j8xVar3, ty8.d, m29.d, uy8.d, q29.d);
                } else if (w8xVar.equals(p8x.a)) {
                    mx8 mx8Var111113 = zfx.a;
                    k8xVar = b(j8xVar3, by8.d, b29.d, cy8.d, z19.d);
                } else if (w8xVar.equals(r8x.a)) {
                    mx8 mx8Var111114 = zfx.a;
                    k8xVar = b(j8xVar3, ky8.d, m29.d, ly8.d, e29.d);
                } else if (w8xVar.equals(u8x.a)) {
                    i13 = x8x.b[j8xVar3.ordinal()];
                    if (i13 != 1) {
                        mx8 mx8Var111115 = zfx.a;
                        k8xVar = new k8x(py8.d, l29.d);
                    } else if (i13 != 2) {
                        mx8 mx8Var111116 = zfx.a;
                        k8xVar = new k8x(ry8.d, o29.d);
                    } else if (i13 == 3) {
                        k530.a();
                        return;
                    } else {
                        mx8 mx8Var111117 = zfx.a;
                        k8xVar = new k8x(null, o29.d);
                    }
                } else if (w8xVar.equals(s8x.a)) {
                    i12 = x8x.b[j8xVar3.ordinal()];
                    if (i12 != 1) {
                        mx8 mx8Var111118 = zfx.a;
                        k8xVar = new k8x(my8.d, m29.d);
                    } else if (i12 != 2) {
                        mx8 mx8Var111119 = zfx.a;
                        k8xVar = new k8x(w19.d, f29.d);
                    } else if (i12 == 3) {
                        k530.a();
                        return;
                    } else {
                        mx8 mx8Var1111110 = zfx.a;
                        k8xVar = new k8x(null, l29.d);
                    }
                } else if (w8xVar instanceof q8x) {
                    k530.a();
                    return;
                } else {
                    q8x q8xVar6 = (q8x) w8xVar;
                    k8xVar = new k8x(q8xVar6.a, q8xVar6.b);
                }
                ufx ufxVar8 = k8xVar.a;
                ufxVar = k8xVar.b;
                m8gVar = m8g.ExtraSmall;
                yiy yiyVar6 = n8xVar.b;
                cso csoVar6 = n8xVar.a;
                float f19 = n8xVar.c;
                float f110 = n8xVar.d;
                l8x l8xVar6 = new l8x(ufxVar8, ufxVar, yiyVar6, csoVar6, m8gVar, f19, f110);
                ja3 ja3Var6 = jy9.m;
                i14 = i8;
                j42 j42Var6 = new j42(b, true, new b31((byte) 25));
                o7l o7lVarW6 = e78.w(ut3.E0(phw.b(e78.p(o7lVar4, new x4u(l8xVar6, (byte) 11)), 0.0f, f110, 1), csoVar6));
                int i113 = i14 & 14;
                String strC6 = cpyVar.c(wceVar, i113);
                if (w8xVar instanceof p8x) {
                    str = "statusbadge-caution";
                } else if (w8xVar instanceof q8x) {
                    str = "statusbadge-custom";
                } else if (w8xVar instanceof r8x) {
                    str = "statusbadge-info";
                } else if (w8xVar instanceof s8x) {
                    str = "statusbadge-inverse";
                } else if (w8xVar instanceof t8x) {
                    str = "statusbadge-negative";
                } else if (w8xVar instanceof u8x) {
                    str = "statusbadge-neutral";
                } else {
                    if (w8xVar instanceof v8x) {
                        k530.a();
                        return;
                    }
                    str = "statusbadge-positive";
                }
                o7l o7lVarB6 = u2j.B(o7lVarW6, new o8x(strC6, str, j8xVar3.name()), wceVar, 0);
                idu iduVarA6 = hdu.a(j42Var6, ja3Var6, wceVar, 48);
                int iHashCode6 = Long.hashCode(wceVar.T);
                q2q q2qVarP6 = wceVar.p();
                o7l o7lVarF6 = e78.F(wceVar, o7lVarB6);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA6, ik5.g);
                h7z.f(wceVar, q2qVarP6, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode6), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF6, ik5.d);
                if (x8gVar2 == null) {
                    wceVar.F0(-2071241928);
                    wceVar.w(false);
                    x8gVar4 = x8gVar2;
                } else {
                    wceVar.F0(-2071241927);
                    ofj ofjVar6 = ofj.p;
                    if (z5) {
                        ufxVar2 = ufxVar;
                    } else {
                        ufxVar2 = null;
                    }
                    x8g x8gVar10 = x8gVar2;
                    ofjVar6.o(x8gVar10, null, null, m8gVar, ufxVar2, wceVar, (i14 >> 15) & SyslogConstants.LOG_ALERT, 4);
                    x8gVar4 = x8gVar10;
                    wceVar.w(false);
                }
                vlf.u.t(cpyVar, yiyVar6, null, false, null, null, null, ufxVar, null, null, 2, 1, null, 0, wceVar, i113, 432, 26364);
                wceVar = wceVar;
                wceVar.w(true);
                z4 = z5;
                j8xVar2 = j8xVar3;
                x8gVar3 = x8gVar4;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                j8xVar2 = j8xVar;
                z4 = z2;
                o7lVar3 = o7lVar2;
                x8gVar3 = x8gVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: i8x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.a(cpyVar, w8xVar, o7lVar3, j8xVar2, m8xVar, x8gVar3, z4, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 196608;
        x8gVar2 = x8gVar;
        i8 = 1572864 | i3;
        i9 = i2 & 128;
        if (i9 != 0) {
            if ((12582912 & i) == 0) {
                z2 = z;
                if (wceVar.i(z2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i8 |= i10;
            }
            if ((100663296 & i) != 0) {
                if (wceVar.h(this)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i8 |= i15;
            }
            if ((38347923 & i8) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i8 & 1, z3)) {
                if (i17 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    j8xVar3 = j8x.Strong;
                } else {
                    j8xVar3 = j8xVar;
                }
                if (i6 != 0) {
                    x8gVar2 = null;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (x8gVar2 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                i11 = x8x.a[m8xVar.ordinal()];
                if (i11 != 1) {
                    if (z6) {
                        f = y29.C;
                    } else {
                        f = 10.0f;
                    }
                    float f111 = y29.C;
                    n8xVar = new n8x(new cso(f, f111, 10.0f, f111), viy.Size100, y29.l, 32.0f);
                } else {
                    if (i11 == 2) {
                        k530.a();
                        return;
                    }
                    if (z6) {
                        f2 = 2.0f;
                    } else {
                        f2 = 4.0f;
                    }
                    n8xVar = new n8x(new cso(f2, 2.0f, 4.0f, 2.0f), viy.Size50, c, 18.0f);
                }
                if (w8xVar.equals(t8x.a)) {
                    mx8 mx8Var1111111 = zfx.a;
                    k8xVar = b(j8xVar3, hy8.d, m29.d, iy8.d, d29.d);
                } else if (w8xVar.equals(v8x.a)) {
                    mx8 mx8Var1111112 = zfx.a;
                    k8xVar = b(j8xVar3, ty8.d, m29.d, uy8.d, q29.d);
                } else if (w8xVar.equals(p8x.a)) {
                    mx8 mx8Var1111113 = zfx.a;
                    k8xVar = b(j8xVar3, by8.d, b29.d, cy8.d, z19.d);
                } else if (w8xVar.equals(r8x.a)) {
                    mx8 mx8Var1111114 = zfx.a;
                    k8xVar = b(j8xVar3, ky8.d, m29.d, ly8.d, e29.d);
                } else if (w8xVar.equals(u8x.a)) {
                    i13 = x8x.b[j8xVar3.ordinal()];
                    if (i13 != 1) {
                        mx8 mx8Var1111115 = zfx.a;
                        k8xVar = new k8x(py8.d, l29.d);
                    } else if (i13 != 2) {
                        mx8 mx8Var1111116 = zfx.a;
                        k8xVar = new k8x(ry8.d, o29.d);
                    } else if (i13 == 3) {
                        k530.a();
                        return;
                    } else {
                        mx8 mx8Var1111117 = zfx.a;
                        k8xVar = new k8x(null, o29.d);
                    }
                } else if (w8xVar.equals(s8x.a)) {
                    i12 = x8x.b[j8xVar3.ordinal()];
                    if (i12 != 1) {
                        mx8 mx8Var1111118 = zfx.a;
                        k8xVar = new k8x(my8.d, m29.d);
                    } else if (i12 != 2) {
                        mx8 mx8Var1111119 = zfx.a;
                        k8xVar = new k8x(w19.d, f29.d);
                    } else if (i12 == 3) {
                        k530.a();
                        return;
                    } else {
                        mx8 mx8Var11111110 = zfx.a;
                        k8xVar = new k8x(null, l29.d);
                    }
                } else if (w8xVar instanceof q8x) {
                    k530.a();
                    return;
                } else {
                    q8x q8xVar7 = (q8x) w8xVar;
                    k8xVar = new k8x(q8xVar7.a, q8xVar7.b);
                }
                ufx ufxVar9 = k8xVar.a;
                ufxVar = k8xVar.b;
                m8gVar = m8g.ExtraSmall;
                yiy yiyVar7 = n8xVar.b;
                cso csoVar7 = n8xVar.a;
                float f112 = n8xVar.c;
                float f113 = n8xVar.d;
                l8x l8xVar7 = new l8x(ufxVar9, ufxVar, yiyVar7, csoVar7, m8gVar, f112, f113);
                ja3 ja3Var7 = jy9.m;
                i14 = i8;
                j42 j42Var7 = new j42(b, true, new b31((byte) 25));
                o7l o7lVarW7 = e78.w(ut3.E0(phw.b(e78.p(o7lVar4, new x4u(l8xVar7, (byte) 11)), 0.0f, f113, 1), csoVar7));
                int i114 = i14 & 14;
                String strC7 = cpyVar.c(wceVar, i114);
                if (w8xVar instanceof p8x) {
                    str = "statusbadge-caution";
                } else if (w8xVar instanceof q8x) {
                    str = "statusbadge-custom";
                } else if (w8xVar instanceof r8x) {
                    str = "statusbadge-info";
                } else if (w8xVar instanceof s8x) {
                    str = "statusbadge-inverse";
                } else if (w8xVar instanceof t8x) {
                    str = "statusbadge-negative";
                } else if (w8xVar instanceof u8x) {
                    str = "statusbadge-neutral";
                } else {
                    if (w8xVar instanceof v8x) {
                        k530.a();
                        return;
                    }
                    str = "statusbadge-positive";
                }
                o7l o7lVarB7 = u2j.B(o7lVarW7, new o8x(strC7, str, j8xVar3.name()), wceVar, 0);
                idu iduVarA7 = hdu.a(j42Var7, ja3Var7, wceVar, 48);
                int iHashCode7 = Long.hashCode(wceVar.T);
                q2q q2qVarP7 = wceVar.p();
                o7l o7lVarF7 = e78.F(wceVar, o7lVarB7);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA7, ik5.g);
                h7z.f(wceVar, q2qVarP7, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode7), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF7, ik5.d);
                if (x8gVar2 == null) {
                    wceVar.F0(-2071241928);
                    wceVar.w(false);
                    x8gVar4 = x8gVar2;
                } else {
                    wceVar.F0(-2071241927);
                    ofj ofjVar7 = ofj.p;
                    if (z5) {
                        ufxVar2 = ufxVar;
                    } else {
                        ufxVar2 = null;
                    }
                    x8g x8gVar11 = x8gVar2;
                    ofjVar7.o(x8gVar11, null, null, m8gVar, ufxVar2, wceVar, (i14 >> 15) & SyslogConstants.LOG_ALERT, 4);
                    x8gVar4 = x8gVar11;
                    wceVar.w(false);
                }
                vlf.u.t(cpyVar, yiyVar7, null, false, null, null, null, ufxVar, null, null, 2, 1, null, 0, wceVar, i114, 432, 26364);
                wceVar = wceVar;
                wceVar.w(true);
                z4 = z5;
                j8xVar2 = j8xVar3;
                x8gVar3 = x8gVar4;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                j8xVar2 = j8xVar;
                z4 = z2;
                o7lVar3 = o7lVar2;
                x8gVar3 = x8gVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: i8x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.a(cpyVar, w8xVar, o7lVar3, j8xVar2, m8xVar, x8gVar3, z4, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i8 = 14155776 | i3;
        z2 = z;
        if ((100663296 & i) != 0) {
            if (wceVar.h(this)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i8 |= i15;
        }
        if ((38347923 & i8) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i8 & 1, z3)) {
            if (i17 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i4 != 0) {
                j8xVar3 = j8x.Strong;
            } else {
                j8xVar3 = j8xVar;
            }
            if (i6 != 0) {
                x8gVar2 = null;
            }
            if (i9 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (x8gVar2 != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            i11 = x8x.a[m8xVar.ordinal()];
            if (i11 != 1) {
                if (z6) {
                    f = y29.C;
                } else {
                    f = 10.0f;
                }
                float f114 = y29.C;
                n8xVar = new n8x(new cso(f, f114, 10.0f, f114), viy.Size100, y29.l, 32.0f);
            } else {
                if (i11 == 2) {
                    k530.a();
                    return;
                }
                if (z6) {
                    f2 = 2.0f;
                } else {
                    f2 = 4.0f;
                }
                n8xVar = new n8x(new cso(f2, 2.0f, 4.0f, 2.0f), viy.Size50, c, 18.0f);
            }
            if (w8xVar.equals(t8x.a)) {
                mx8 mx8Var11111111 = zfx.a;
                k8xVar = b(j8xVar3, hy8.d, m29.d, iy8.d, d29.d);
            } else if (w8xVar.equals(v8x.a)) {
                mx8 mx8Var11111112 = zfx.a;
                k8xVar = b(j8xVar3, ty8.d, m29.d, uy8.d, q29.d);
            } else if (w8xVar.equals(p8x.a)) {
                mx8 mx8Var11111113 = zfx.a;
                k8xVar = b(j8xVar3, by8.d, b29.d, cy8.d, z19.d);
            } else if (w8xVar.equals(r8x.a)) {
                mx8 mx8Var11111114 = zfx.a;
                k8xVar = b(j8xVar3, ky8.d, m29.d, ly8.d, e29.d);
            } else if (w8xVar.equals(u8x.a)) {
                i13 = x8x.b[j8xVar3.ordinal()];
                if (i13 != 1) {
                    mx8 mx8Var11111115 = zfx.a;
                    k8xVar = new k8x(py8.d, l29.d);
                } else if (i13 != 2) {
                    mx8 mx8Var11111116 = zfx.a;
                    k8xVar = new k8x(ry8.d, o29.d);
                } else if (i13 == 3) {
                    k530.a();
                    return;
                } else {
                    mx8 mx8Var11111117 = zfx.a;
                    k8xVar = new k8x(null, o29.d);
                }
            } else if (w8xVar.equals(s8x.a)) {
                i12 = x8x.b[j8xVar3.ordinal()];
                if (i12 != 1) {
                    mx8 mx8Var11111118 = zfx.a;
                    k8xVar = new k8x(my8.d, m29.d);
                } else if (i12 != 2) {
                    mx8 mx8Var11111119 = zfx.a;
                    k8xVar = new k8x(w19.d, f29.d);
                } else if (i12 == 3) {
                    k530.a();
                    return;
                } else {
                    mx8 mx8Var111111110 = zfx.a;
                    k8xVar = new k8x(null, l29.d);
                }
            } else if (w8xVar instanceof q8x) {
                k530.a();
                return;
            } else {
                q8x q8xVar8 = (q8x) w8xVar;
                k8xVar = new k8x(q8xVar8.a, q8xVar8.b);
            }
            ufx ufxVar10 = k8xVar.a;
            ufxVar = k8xVar.b;
            m8gVar = m8g.ExtraSmall;
            yiy yiyVar8 = n8xVar.b;
            cso csoVar8 = n8xVar.a;
            float f115 = n8xVar.c;
            float f116 = n8xVar.d;
            l8x l8xVar8 = new l8x(ufxVar10, ufxVar, yiyVar8, csoVar8, m8gVar, f115, f116);
            ja3 ja3Var8 = jy9.m;
            i14 = i8;
            j42 j42Var8 = new j42(b, true, new b31((byte) 25));
            o7l o7lVarW8 = e78.w(ut3.E0(phw.b(e78.p(o7lVar4, new x4u(l8xVar8, (byte) 11)), 0.0f, f116, 1), csoVar8));
            int i115 = i14 & 14;
            String strC8 = cpyVar.c(wceVar, i115);
            if (w8xVar instanceof p8x) {
                str = "statusbadge-caution";
            } else if (w8xVar instanceof q8x) {
                str = "statusbadge-custom";
            } else if (w8xVar instanceof r8x) {
                str = "statusbadge-info";
            } else if (w8xVar instanceof s8x) {
                str = "statusbadge-inverse";
            } else if (w8xVar instanceof t8x) {
                str = "statusbadge-negative";
            } else if (w8xVar instanceof u8x) {
                str = "statusbadge-neutral";
            } else {
                if (w8xVar instanceof v8x) {
                    k530.a();
                    return;
                }
                str = "statusbadge-positive";
            }
            o7l o7lVarB8 = u2j.B(o7lVarW8, new o8x(strC8, str, j8xVar3.name()), wceVar, 0);
            idu iduVarA8 = hdu.a(j42Var8, ja3Var8, wceVar, 48);
            int iHashCode8 = Long.hashCode(wceVar.T);
            q2q q2qVarP8 = wceVar.p();
            o7l o7lVarF8 = e78.F(wceVar, o7lVarB8);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA8, ik5.g);
            h7z.f(wceVar, q2qVarP8, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode8), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF8, ik5.d);
            if (x8gVar2 == null) {
                wceVar.F0(-2071241928);
                wceVar.w(false);
                x8gVar4 = x8gVar2;
            } else {
                wceVar.F0(-2071241927);
                ofj ofjVar8 = ofj.p;
                if (z5) {
                    ufxVar2 = ufxVar;
                } else {
                    ufxVar2 = null;
                }
                x8g x8gVar12 = x8gVar2;
                ofjVar8.o(x8gVar12, null, null, m8gVar, ufxVar2, wceVar, (i14 >> 15) & SyslogConstants.LOG_ALERT, 4);
                x8gVar4 = x8gVar12;
                wceVar.w(false);
            }
            vlf.u.t(cpyVar, yiyVar8, null, false, null, null, null, ufxVar, null, null, 2, 1, null, 0, wceVar, i115, 432, 26364);
            wceVar = wceVar;
            wceVar.w(true);
            z4 = z5;
            j8xVar2 = j8xVar3;
            x8gVar3 = x8gVar4;
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            j8xVar2 = j8xVar;
            z4 = z2;
            o7lVar3 = o7lVar2;
            x8gVar3 = x8gVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: i8x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.a(cpyVar, w8xVar, o7lVar3, j8xVar2, m8xVar, x8gVar3, z4, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}
