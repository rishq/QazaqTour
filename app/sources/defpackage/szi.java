package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.database.SQLException;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Base64;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class szi {
    public static final /* synthetic */ int a = 0;

    public static final void A(ny20 ny20Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        ny20Var.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1228260093);
        int i2 = i | (wceVar2.h(ny20Var) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            float f = hw9.a;
            a0t a0tVar = a0t.g;
            bpy bpyVar = new bpy(R.string.trail_advanced_conditions_card_button_label);
            bpy bpyVar2 = new bpy(R.string.accessibility_image_of_map_inset_action);
            String str = ny20Var.a;
            if (str == null) {
                str = null;
            }
            Integer num = ny20Var.c;
            wceVar = wceVar2;
            a0tVar.z(bpyVar, bpyVar2, function0, o7lVar, str != null ? new fw9(str) : null, num != null ? new ew9(num.intValue()) : null, null, null, 0, false, false, true, 0.0f, 0.0f, wceVar, (i2 << 3) & 8064, 48, 14272);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iu20(ny20Var, function0, o7lVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r11 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r10 <= r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r9 >= r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r8 <= r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r21 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r21 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r21 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        r1 = r11 - r19.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r21 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        r1 = r19.a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r21 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r1 = r9 - r19.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r21 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r1 = r19.b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (r1 >= 0.0f) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r21 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r21 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r21 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        if (r11 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        if (r1 >= r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0090, code lost:
    
        defpackage.k530.f("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0094, code lost:
    
        defpackage.k530.f("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0098, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean B(defpackage.zis r18, defpackage.zis r19, defpackage.zis r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = C(r3, r2, r0)
            float r5 = r2.b
            float r6 = r2.d
            float r7 = r2.a
            float r2 = r2.c
            float r8 = r0.d
            float r9 = r0.b
            float r10 = r0.c
            float r11 = r0.a
            r12 = 0
            if (r4 != 0) goto L9c
            boolean r0 = C(r3, r1, r0)
            if (r0 != 0) goto L27
            goto L9c
        L27:
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r13 = 6
            r14 = 5
            r15 = 4
            r18 = 1
            r0 = 3
            if (r3 != r0) goto L36
            int r16 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L36:
            if (r3 != r15) goto L3d
            int r16 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r16 > 0) goto L98
            goto L4a
        L3d:
            if (r3 != r14) goto L44
            int r16 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L44:
            if (r3 != r13) goto L99
            int r16 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r16 > 0) goto L98
        L4a:
            if (r3 != r0) goto L4d
            goto L4f
        L4d:
            if (r3 != r15) goto L50
        L4f:
            return r18
        L50:
            if (r3 != r0) goto L57
            float r1 = r1.c
            float r1 = r11 - r1
            goto L69
        L57:
            if (r3 != r15) goto L5d
            float r1 = r1.a
            float r1 = r1 - r10
            goto L69
        L5d:
            if (r3 != r14) goto L64
            float r1 = r1.d
            float r1 = r9 - r1
            goto L69
        L64:
            if (r3 != r13) goto L94
            float r1 = r1.b
            float r1 = r1 - r8
        L69:
            r16 = 0
            int r17 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r17 >= 0) goto L71
            r1 = r16
        L71:
            if (r3 != r0) goto L75
            float r11 = r11 - r7
            goto L83
        L75:
            if (r3 != r15) goto L7a
            float r11 = r2 - r10
            goto L83
        L7a:
            if (r3 != r14) goto L7f
            float r11 = r9 - r5
            goto L83
        L7f:
            if (r3 != r13) goto L90
            float r11 = r6 - r8
        L83:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8a
            r11 = r0
        L8a:
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r18
        L8f:
            return r12
        L90:
            defpackage.k530.f(r4)
            return r12
        L94:
            defpackage.k530.f(r4)
            return r12
        L98:
            return r18
        L99:
            defpackage.k530.f(r4)
        L9c:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.szi.B(zis, zis, zis, int):boolean");
    }

    public static final boolean C(int i, zis zisVar, zis zisVar2) {
        if (i == 3 || i == 4) {
            return zisVar.d > zisVar2.b && zisVar.b < zisVar2.d;
        }
        if (i == 5 || i == 6) {
            return zisVar.c > zisVar2.a && zisVar.a < zisVar2.c;
        }
        k530.f("This function should only be used for 2-D focus search");
        return false;
    }

    public static final void D(gnd gndVar, cil cilVar) {
        if (!gndVar.b.o) {
            gmg.b("visitChildren called on an unattached node");
        }
        cil cilVar2 = new cil(new n7l[16]);
        n7l n7lVar = gndVar.b;
        n7l n7lVar2 = n7lVar.g;
        if (n7lVar2 == null) {
            ln1.g(cilVar2, n7lVar);
        } else {
            cilVar2.c(n7lVar2);
        }
        while (true) {
            int i = cilVar2.d;
            if (i == 0) {
                return;
            }
            n7l n7lVarT0 = (n7l) cilVar2.n(i - 1);
            if ((n7lVarT0.e & 1024) == 0) {
                ln1.g(cilVar2, n7lVarT0);
            } else {
                while (n7lVarT0 != null) {
                    if ((n7lVarT0.d & 1024) != 0) {
                        cil cilVar3 = null;
                        while (n7lVarT0 != null) {
                            if (n7lVarT0 instanceof gnd) {
                                gnd gndVar2 = (gnd) n7lVarT0;
                                if (gndVar2.o && !ln1.y0(gndVar2).R) {
                                    if (gndVar2.e1().a) {
                                        cilVar.c(gndVar2);
                                    } else {
                                        D(gndVar2, cilVar);
                                    }
                                }
                            } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                int i2 = 0;
                                for (n7l n7lVar3 = ((du8) n7lVarT0).q; n7lVar3 != null; n7lVar3 = n7lVar3.g) {
                                    if ((n7lVar3.d & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            n7lVarT0 = n7lVar3;
                                        } else {
                                            if (cilVar3 == null) {
                                                cilVar3 = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar3.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar3.c(n7lVar3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar3);
                        }
                        break;
                    }
                    n7lVarT0 = n7lVarT0.g;
                }
            }
        }
    }

    public static void E(zxm zxmVar, ebx ebxVar) {
        vpo vpoVar = new vpo((byte) 25);
        ebxVar.getClass();
        ((uy2) zxmVar.d).d(ebxVar, vpoVar);
    }

    public static final qgn F(tcs tcsVar, sfk sfkVar) {
        tcsVar.getClass();
        if (tcsVar instanceof mcs) {
            return sfkVar.c0(((mcs) tcsVar).c);
        }
        if (tcsVar instanceof pcs) {
            return sfkVar.f0(((pcs) tcsVar).c);
        }
        if (tcsVar instanceof scs) {
            Object objG0 = sfkVar.g0(((scs) tcsVar).c);
            return objG0 instanceof m5e ? ((m5e) objG0).b() : new we5(objG0, (byte) 1);
        }
        k530.a();
        return null;
    }

    public static final gnd G(cil cilVar, zis zisVar, int i) {
        zis zisVarI;
        gnd gndVar = null;
        if (i == 3) {
            zisVarI = zisVar.i((zisVar.c - zisVar.a) + 1.0f, 0.0f);
        } else if (i == 4) {
            zisVarI = zisVar.i(-((zisVar.c - zisVar.a) + 1.0f), 0.0f);
        } else if (i == 5) {
            zisVarI = zisVar.i(0.0f, (zisVar.d - zisVar.b) + 1.0f);
        } else {
            if (i != 6) {
                k530.f("This function should only be used for 2-D focus search");
                return null;
            }
            zisVarI = zisVar.i(0.0f, -((zisVar.d - zisVar.b) + 1.0f));
        }
        Object[] objArr = cilVar.b;
        int i2 = cilVar.d;
        for (int i3 = 0; i3 < i2; i3++) {
            gnd gndVar2 = (gnd) objArr[i3];
            if (yg8.K(gndVar2)) {
                zis zisVarB = yg8.B(gndVar2);
                if (O(zisVarB, zisVarI, zisVar, i)) {
                    gndVar = gndVar2;
                    zisVarI = zisVarB;
                }
            }
        }
        return gndVar;
    }

    public static final boolean H(gnd gndVar, int i, Function1 function1) {
        zis zisVar;
        cil cilVar = new cil(new gnd[16]);
        D(gndVar, cilVar);
        int i2 = cilVar.d;
        if (i2 <= 1) {
            gnd gndVar2 = (gnd) (i2 == 0 ? null : cilVar.b[0]);
            if (gndVar2 != null) {
                return ((Boolean) function1.invoke(gndVar2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                zis zisVarB = yg8.B(gndVar);
                float f = zisVarB.a;
                float f2 = zisVarB.b;
                zisVar = new zis(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    k530.f("This function should only be used for 2-D focus search");
                    return false;
                }
                zis zisVarB2 = yg8.B(gndVar);
                float f3 = zisVarB2.c;
                float f4 = zisVarB2.d;
                zisVar = new zis(f3, f4, f3, f4);
            }
            gnd gndVarG = G(cilVar, zisVar, i);
            if (gndVarG != null) {
                return ((Boolean) function1.invoke(gndVarG)).booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0029  */
    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[EDGE_INSN: B:44:0x008b->B:40:0x008b BREAK  A[LOOP:0: B:10:0x0011->B:48:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x006c A[SYNTHETIC] */
    public static final List I(pnj pnjVar, int i, int i2) {
        LinkedHashMap linkedHashMap;
        TreeMap treeMap;
        Pair pair;
        Iterator it;
        boolean z;
        int iIntValue;
        TreeMap treeMap2;
        if (i == i2) {
            return y9a.b;
        }
        boolean z2 = i2 > i;
        ArrayList arrayList = new ArrayList();
        do {
            if (!z2) {
                if (i <= i2) {
                    return arrayList;
                }
                linkedHashMap = pnjVar.a;
                if (z2) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap2 == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap, treeMap.keySet());
                    }
                }
                if (pair == null) {
                    Map map = (Map) pair.b;
                    it = ((Iterable) pair.c).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z2) {
                            if (i + 1 <= iIntValue) {
                                continue;
                            }
                        } else if (i2 <= iIntValue) {
                            continue;
                        }
                    }
                } else {
                    break;
                    break;
                }
            } else {
                if (i >= i2) {
                    return arrayList;
                }
                linkedHashMap = pnjVar.a;
                if (z2) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap2 == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap, treeMap.keySet());
                    }
                }
                if (pair == null) {
                    Map map2 = (Map) pair.b;
                    it = ((Iterable) pair.c).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z2) {
                            if (i2 <= iIntValue && iIntValue < i) {
                                Object obj = map2.get(Integer.valueOf(iIntValue));
                                obj.getClass();
                                arrayList.add(obj);
                                z = true;
                                i = iIntValue;
                                break;
                                break;
                            }
                        } else if (i + 1 <= iIntValue && iIntValue <= i2) {
                            Object obj2 = map2.get(Integer.valueOf(iIntValue));
                            obj2.getClass();
                            arrayList.add(obj2);
                            z = true;
                            i = iIntValue;
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
        } while (z);
        return null;
    }

    public static final boolean J(int i, cc1 cc1Var, gnd gndVar, zis zisVar) {
        if (Y(i, cc1Var, gndVar, zisVar)) {
            return true;
        }
        Boolean bool = (Boolean) keh.o0(gndVar, i, new tpw(((omd) ((a41) ln1.z0(gndVar)).getFocusOwner()).g(), gndVar, zisVar, i, cc1Var));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final npa K(bat batVar) {
        batVar.getClass();
        if (batVar instanceof z9t) {
            return ((z9t) batVar).a.g;
        }
        if (batVar instanceof aat) {
            return ((aat) batVar).a.e;
        }
        k530.a();
        return null;
    }

    public static Bundle L(Notification notification) {
        return notification.extras;
    }

    public static final jge M(bat batVar) {
        batVar.getClass();
        if (batVar instanceof z9t) {
            return ((z9t) batVar).a.h;
        }
        if (batVar instanceof aat) {
            return ((aat) batVar).a.f;
        }
        k530.a();
        return null;
    }

    public static final Long N(qzi qziVar) {
        qziVar.getClass();
        if (!qziVar.b) {
            return null;
        }
        if (qziVar instanceof kzi) {
            return Long.valueOf(((kzi) qziVar).g);
        }
        return qziVar instanceof hzi ? 1000L : null;
    }

    public static final boolean O(zis zisVar, zis zisVar2, zis zisVar3, int i) {
        if (!P(i, zisVar, zisVar3)) {
            return false;
        }
        if (P(i, zisVar2, zisVar3) && !B(zisVar3, zisVar, zisVar2, i)) {
            return !B(zisVar3, zisVar2, zisVar, i) && Q(i, zisVar3, zisVar) < Q(i, zisVar3, zisVar2);
        }
        return true;
    }

    public static final boolean P(int i, zis zisVar, zis zisVar2) {
        if (i == 3) {
            float f = zisVar2.c;
            float f2 = zisVar2.a;
            float f3 = zisVar.c;
            return (f > f3 || f2 >= f3) && f2 > zisVar.a;
        }
        if (i == 4) {
            float f4 = zisVar2.a;
            float f5 = zisVar2.c;
            float f6 = zisVar.a;
            return (f4 < f6 || f5 <= f6) && f5 < zisVar.c;
        }
        if (i == 5) {
            float f7 = zisVar2.d;
            float f8 = zisVar2.b;
            float f9 = zisVar.d;
            return (f7 > f9 || f8 >= f9) && f8 > zisVar.b;
        }
        if (i != 6) {
            k530.f("This function should only be used for 2-D focus search");
            return false;
        }
        float f10 = zisVar2.b;
        float f11 = zisVar2.d;
        float f12 = zisVar.b;
        return (f10 < f12 || f11 <= f12) && f11 < zisVar.d;
    }

    public static final long Q(int i, zis zisVar, zis zisVar2) {
        float f;
        float f2;
        float fA;
        float f3;
        float f4;
        if (i == 3) {
            f = zisVar.a;
            f2 = zisVar2.c;
        } else if (i == 4) {
            f = zisVar2.a;
            f2 = zisVar.c;
        } else if (i == 5) {
            f = zisVar.b;
            f2 = zisVar2.d;
        } else {
            if (i != 6) {
                k530.f("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = zisVar2.b;
            f2 = zisVar.d;
        }
        float f5 = f - f2;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        long j = (long) f5;
        if (i == 3 || i == 4) {
            float f6 = zisVar.b;
            fA = cy3.a(zisVar.d, f6, 2.0f, f6);
            f3 = zisVar2.b;
            f4 = zisVar2.d;
        } else {
            if (i != 5 && i != 6) {
                k530.f("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f7 = zisVar.a;
            fA = cy3.a(zisVar.c, f7, 2.0f, f7);
            f3 = zisVar2.a;
            f4 = zisVar2.c;
        }
        long j2 = (long) (fA - (((f4 - f3) / 2.0f) + f3));
        return (j2 * j2) + (13 * j * j);
    }

    public static final boolean R(ia8 ia8Var, int i, int i2) {
        ia8Var.getClass();
        if (i > i2 && ia8Var.l) {
            return false;
        }
        Set set = ia8Var.m;
        return ia8Var.k && (set == null || !set.contains(Integer.valueOf(i)));
    }

    public static final id20 S(ArrayList arrayList) {
        return arrayList.isEmpty() ? new id20(3, new double[]{0.0d, 0.0d, 0.0d}) : Z(arrayList).j(Integer.valueOf(arrayList.size()));
    }

    public static rkk T(vah vahVar, elj eljVar) {
        vahVar.b();
        qkk qkkVar = null;
        ib1 ib1Var = null;
        ib1 ib1VarP0 = null;
        boolean zH = false;
        while (vahVar.g()) {
            String strP = vahVar.P();
            strP.getClass();
            switch (strP) {
                case "o":
                    ib1VarP0 = bb20.p0(vahVar, eljVar);
                    break;
                case "pt":
                    ib1Var = new ib1(lih.a(vahVar, eljVar, ib20.c(), wwv.b, false), (byte) 4);
                    break;
                case "inv":
                    zH = vahVar.h();
                    break;
                case "mode":
                    String strM = vahVar.m();
                    strM.getClass();
                    switch (strM) {
                        case "a":
                            qkkVar = qkk.MASK_MODE_ADD;
                            break;
                        case "i":
                            eljVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            qkkVar = qkk.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            qkkVar = qkk.MASK_MODE_NONE;
                            break;
                        case "s":
                            qkkVar = qkk.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            ygj.b("Unknown mask mode " + strP + ". Defaulting to Add.");
                            qkkVar = qkk.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    vahVar.y();
                    break;
            }
        }
        vahVar.e();
        return new rkk(qkkVar, ib1Var, ib1VarP0, zH);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    public static final l61 U(String str, rk5 rk5Var, int i) {
        Object fctVar;
        l61 l61Var;
        boolean z = (((i & 14) ^ 6) > 4 && ((wce) rk5Var).h(str)) || (i & 6) == 4;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (z || objO0 == qk5.a) {
            if (str != null) {
                try {
                    ect ectVar = gct.c;
                    byte[] bArrDecode = Base64.decode(str, 0);
                    bArrDecode.getClass();
                    fctVar = new t9q(new l61(wgj.T(bArrDecode)));
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                if (fctVar instanceof fct) {
                    fctVar = null;
                }
                t9q t9qVar = (t9q) fctVar;
                l61 l61Var2 = t9qVar != null ? t9qVar.a : null;
                t9q t9qVar2 = l61Var2 != null ? new t9q(l61Var2) : null;
                if (t9qVar2 != null) {
                    l61Var = t9qVar2.a;
                } else {
                    l61Var = null;
                }
            } else {
                l61Var = null;
            }
            objO0 = l61Var != null ? new t9q(l61Var) : null;
            wceVar.R0(objO0);
        }
        t9q t9qVar3 = (t9q) objO0;
        if (t9qVar3 != null) {
            return t9qVar3.a;
        }
        return null;
    }

    public static void V(wz6 wz6Var) {
        wz6Var.k = -3.4028235E38f;
        wz6Var.j = Level.ALL_INT;
        CharSequence charSequenceValueOf = wz6Var.a;
        if (charSequenceValueOf instanceof Spanned) {
            if (!(charSequenceValueOf instanceof Spannable)) {
                charSequenceValueOf = SpannableString.valueOf(charSequenceValueOf);
                wz6Var.a = charSequenceValueOf;
                wz6Var.b = null;
            }
            charSequenceValueOf.getClass();
            Spannable spannable = (Spannable) charSequenceValueOf;
            for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                if ((obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    public static float W(int i, int i2, int i3, float f) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else {
            if (i != 1) {
                if (i != 2) {
                    return -3.4028235E38f;
                }
                return f;
            }
            f2 = i2;
        }
        return f * f2;
    }

    public static final vzz X(oxz oxzVar) {
        oxzVar.getClass();
        if (oxzVar.equals(gxz.a)) {
            return new vzz(true, true, 12);
        }
        if (oxzVar instanceof jxz) {
            return new vzz(true, true, 8);
        }
        if (oxzVar.equals(lxz.a) || oxzVar.equals(mxz.a)) {
            return new vzz(false, false, 12);
        }
        if (oxzVar.equals(kxz.a)) {
            return new vzz(false, true, 4);
        }
        k530.a();
        return null;
    }

    public static final boolean Y(int i, cc1 cc1Var, gnd gndVar, zis zisVar) {
        gnd gndVarG;
        cil cilVar = new cil(new gnd[16]);
        if (!gndVar.b.o) {
            gmg.b("visitChildren called on an unattached node");
        }
        cil cilVar2 = new cil(new n7l[16]);
        n7l n7lVar = gndVar.b;
        n7l n7lVar2 = n7lVar.g;
        if (n7lVar2 == null) {
            ln1.g(cilVar2, n7lVar);
        } else {
            cilVar2.c(n7lVar2);
        }
        while (true) {
            int i2 = cilVar2.d;
            if (i2 == 0) {
                break;
            }
            n7l n7lVarT0 = (n7l) cilVar2.n(i2 - 1);
            if ((n7lVarT0.e & 1024) == 0) {
                ln1.g(cilVar2, n7lVarT0);
            } else {
                while (n7lVarT0 != null) {
                    if ((n7lVarT0.d & 1024) != 0) {
                        cil cilVar3 = null;
                        while (n7lVarT0 != null) {
                            if (n7lVarT0 instanceof gnd) {
                                gnd gndVar2 = (gnd) n7lVarT0;
                                if (gndVar2.o) {
                                    cilVar.c(gndVar2);
                                }
                            } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                int i3 = 0;
                                for (n7l n7lVar3 = ((du8) n7lVarT0).q; n7lVar3 != null; n7lVar3 = n7lVar3.g) {
                                    if ((n7lVar3.d & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            n7lVarT0 = n7lVar3;
                                        } else {
                                            if (cilVar3 == null) {
                                                cilVar3 = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar3.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar3.c(n7lVar3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar3);
                        }
                        break;
                    }
                    n7lVarT0 = n7lVarT0.g;
                }
            }
        }
        while (cilVar.d != 0 && (gndVarG = G(cilVar, zisVar, i)) != null) {
            if (gndVarG.e1().a) {
                return ((Boolean) cc1Var.invoke(gndVarG)).booleanValue();
            }
            if (J(i, cc1Var, gndVarG, zisVar)) {
                return true;
            }
            cilVar.l(gndVarG);
        }
        return false;
    }

    public static final id20 Z(ArrayList arrayList) {
        id20 id20Var = new id20(3, new double[]{0.0d, 0.0d, 0.0d});
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            id20Var = id20Var.x((id20) it.next());
        }
        return id20Var;
    }

    public static final void a(x8g x8gVar, cpy cpyVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        cpy cpyVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1431678962);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(x8gVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            cpyVar2 = cpyVar;
            i2 |= wceVar.h(cpyVar2) ? 32 : 16;
        } else {
            cpyVar2 = cpyVar;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            owt owtVarB = pwt.b(y29.C);
            o7l o7lVarI = hzg.i(o7lVar, owtVarB);
            mx8 mx8Var = zfx.a;
            o7l o7lVarC = b.c(uq50.m(o7lVarI, 1.0f, gz8.d.d(wceVar), owtVarB), false, null, null, function0, 15);
            float f = y29.E;
            float f2 = y29.D;
            o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarC, f, 0.0f, f2, 0.0f, 10), 0.0f, f2, 1);
            idu iduVarA = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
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
            ofj ofjVar = ofj.p;
            m8g m8gVar = m8g.Medium;
            ofjVar.o(x8gVar, null, null, m8gVar, null, wceVar, (i2 & 14) | 3120, 20);
            vlf.u.C(cpyVar2, tiy.Size200, new uvh(1.0f, true), null, null, null, 0, 0, null, wceVar, ((i2 >> 3) & 14) | 48, 0, 1016);
            wceVar = wceVar;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.u, null, null, m8gVar, null, wceVar, 3120, 20);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) x8gVar, (Object) cpyVar, function0, o7lVar, i, (byte) 12);
        }
    }

    public static final void a0(int i, String str) {
        throw new SQLException(fbu.f(i, "Error code: ").concat(", message: ".concat(str)));
    }

    public static final void b(qp10 qp10Var, float f, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-587584308);
        int i2 = i | (wceVar.h(qp10Var) ? 4 : 2) | (wceVar.e(f) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Unit unit = Unit.a;
            boolean z = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new qh10(qp10Var, function1, null, b);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            tfg tfgVar = qp10Var.b;
            np10 np10Var = qp10Var.d;
            t(tfgVar, function1, f, np10Var.e, yg8.Q(o41.O(yg8.n(phw.e(l7l.b, 1.0f), np10Var.d.a(wceVar, 0).a, bb20.k)), np10Var.c, new o1r((byte) 28), wceVar, 0), wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | ((i2 << 3) & 896));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jq3((Object) qp10Var, f, (Object) function1, i, (byte) 10);
        }
    }

    public static final crt b0(lr10 lr10Var) {
        lr10Var.getClass();
        List list = lr10Var.c;
        if (list.contains(jr10.Blocking) || list.contains(jr10.BlockedBy)) {
            return crt.Blocked;
        }
        hr10 hr10VarW = a3j.w(lr10Var);
        if (hr10VarW == null) {
            return crt.Hidden;
        }
        gr10 gr10Var = hr10VarW.b;
        if (gr10Var == gr10.RequestFollow) {
            return crt.CanFollow;
        }
        return hr10.f.contains(gr10Var) ? crt.Following : crt.Hidden;
    }

    public static final void c(final boolean z, final Function1 function1, final List list, final Function1 function2, rk5 rk5Var, final int i) {
        int i2;
        Function1 function3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1192171233);
        if ((i & 6) == 0) {
            i2 = (wceVar2.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function3 = function1;
            i2 |= wceVar2.j(function3) ? 32 : 16;
        } else {
            function3 = function1;
        }
        int i3 = i2 | (wceVar2.h(list) ? 256 : 128);
        if ((i & 3072) == 0) {
            i3 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar = wceVar2;
            chg.y.C(new apy("ToolboxDenali"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-1589710844, wceVar2, new ml((byte) 9, (b4e) function3, (Object) list, (Object) function2, z)), wceVar, 905969664, 254);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: c2z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    szi.c(z, function1, list, function2, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final id20 c0(kd20 kd20Var) {
        kd20Var.getClass();
        int i = kd20Var.e;
        if (i == 3) {
            return new id20(kd20Var.l(0), kd20Var.l(1), kd20Var.l(2));
        }
        wg3.l(d6e.h(i, "Vector.toVector3: cannot convert Vector of length ", " to Vector3"));
        return null;
    }

    public static final void d(rp10 rp10Var, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1018014514);
        byte b = 16;
        int i2 = (wceVar.h(rp10Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Unit unit = Unit.a;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = i3 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new hv1(b, null, function1);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            ks ksVarL = doj.L(f7w.Collapsed, wceVar, 0);
            chg chgVar = chg.d;
            boolean z2 = i3 == 32;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new hv00(function1, (byte) 22);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            gh5 gh5Var = ta20.u;
            ufx ufxVar = rp10Var.d.d;
            boolean z3 = ((i2 & 14) == 4) | (i3 == 32);
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new zd00(rp10Var, function1, (byte) 21);
                wceVar.R0(objO2);
            }
            chgVar.d(true, ksVarL, function0, null, gh5Var, null, ufxVar, null, (Function1) objO2, wceVar, 24582, SyslogConstants.LOG_LOCAL5);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new el10(rp10Var, function1, i);
        }
    }

    public static final Boolean d0(int i, cc1 cc1Var, gnd gndVar, zis zisVar) {
        and andVarH1 = gndVar.h1();
        int[] iArr = l210.a;
        int i2 = iArr[andVarH1.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                return Boolean.valueOf(H(gndVar, i, cc1Var));
            }
            if (i2 != 4) {
                k530.a();
                return null;
            }
            if (gndVar.e1().a) {
                return (Boolean) cc1Var.invoke(gndVar);
            }
            return zisVar == null ? Boolean.valueOf(H(gndVar, i, cc1Var)) : Boolean.valueOf(Y(i, cc1Var, gndVar, zisVar));
        }
        gnd gndVarD = yg8.D(gndVar);
        if (gndVarD == null) {
            k530.f("ActiveParent must have a focusedChild");
            return null;
        }
        int i3 = iArr[gndVarD.h1().ordinal()];
        if (i3 != 1) {
            if (i3 == 2 || i3 == 3) {
                if (zisVar == null) {
                    zisVar = yg8.B(gndVarD);
                }
                return Boolean.valueOf(J(i, cc1Var, gndVar, zisVar));
            }
            if (i3 != 4) {
                k530.a();
                return null;
            }
            k530.f("ActiveParent must have a focusedChild");
            return null;
        }
        Boolean boolD0 = d0(i, cc1Var, gndVarD, zisVar);
        if (!Intrinsics.f(boolD0, Boolean.FALSE)) {
            return boolD0;
        }
        if (zisVar == null) {
            if (gndVarD.h1() != and.ActiveParent) {
                k530.f("Searching for active node in inactive hierarchy");
                return null;
            }
            gnd gndVarA = yg8.A(gndVarD);
            if (gndVarA == null) {
                k530.f("ActiveParent must have a focusedChild");
                return null;
            }
            zisVar = yg8.B(gndVarA);
        }
        return Boolean.valueOf(J(i, cc1Var, gndVar, zisVar));
    }

    public static final void e(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-936142114);
        byte b = 4;
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            chg.y.C(new apy("Missing demo"), null, 0.0f, 0.0f, null, null, false, null, szr.K(106137281, wceVar, new e4b(str, b)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 20);
        }
    }

    public static Unit e0() {
        return Unit.a;
    }

    public static final void f(boolean z, tfg tfgVar, x8g x8gVar, cpy cpyVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-92142646);
        byte b = 2;
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.h(tfgVar) ? 32 : 16) | (wceVar.h(x8gVar) ? 256 : 128) | (wceVar.h(cpyVar) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            if (z) {
                wceVar.F0(-537171146);
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new m4m(b);
                    wceVar.R0(objO0);
                }
                yg8.b(48, 1, wceVar, (Function0) objO0, false);
                wceVar.w(false);
            } else {
                wceVar.F0(-537076968);
                wceVar.w(false);
            }
            c5q.e(z, null, 0.0f, false, null, null, szr.K(-686461954, wceVar, new fm(tfgVar, x8gVar, cpyVar, function0, function1, function2, (byte) 16)), wceVar, (i2 & 14) | 1572864, 62);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hg2(z, (Object) tfgVar, (Object) x8gVar, (Object) cpyVar, function0, (b4e) function1, (Object) function2, i, (byte) 6);
        }
    }

    public static final dm00 f0(dm00 dm00Var, int i) {
        List list = dm00Var.b;
        boolean zIsEmpty = list.isEmpty();
        List list2 = dm00Var.d;
        List list3 = dm00Var.c;
        if (zIsEmpty) {
            return dm00Var;
        }
        int iD = ixr.d(i, 0, iz4.i(list));
        Integer num = (Integer) CollectionsKt.W(iD, list3);
        String str = (String) CollectionsKt.W(num != null ? num.intValue() : 0, list2);
        if (str == null) {
            str = "";
        }
        List list4 = dm00Var.a;
        list4.getClass();
        return new dm00(list4, list, list3, list2, iD, str);
    }

    public static final void g(int i, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        int i2;
        o7l o7lVar2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(260458821);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function1) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, vz4.c(c19.d.d(wceVar), 0.8f), bb20.k);
            boolean z = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hxn(function1, b);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(o7lVarN, false, null, null, (Function0) objO0, 15);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarJ0 = ut3.J0(fk3.a.a(l7lVar, jy9.g), 0.0f, 0.0f, 0.0f, 200.0f, 7);
            x05 x05VarA = v05.a(al6.h, jy9.p, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ofj ofjVar = ofj.p;
            w8g w8gVar = new w8g(R.drawable.ic_press_hold);
            String string = new bpy(R.string.landmark_lens_onboarding_adjust_scrim_icon_description).b(wceVar).toString();
            m29 m29Var = m29.d;
            ofjVar.o(w8gVar, string, null, null, m29Var, wceVar, 0, 12);
            e78.d(wceVar, phw.n(l7lVar, y29.E));
            vlf.u.J(new bpy(R.string.landmark_lens_onboarding_adjust_scrim_text), null, new uhy(3), m29Var, null, 0, 0, null, null, null, wceVar, 0, 1010);
            wceVar.w(true);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a8o(function1, o7lVar2, i, (byte) 0);
        }
    }

    public static final void h(ckp ckpVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        iy iyVar;
        ckpVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(793234025);
        int i2 = i | (wceVar.h(ckpVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            bkp bkpVar = ckpVar.b;
            String str = ckpVar.d;
            int i3 = p4p.a[bkpVar.ordinal()];
            if (i3 == 1) {
                iyVar = iy.Danger;
            } else if (i3 == 2) {
                iyVar = iy.Closure;
            } else {
                if (i3 != 3) {
                    k530.a();
                    return;
                }
                iyVar = iy.Info;
            }
            apy apyVar = new apy(ckpVar.c);
            apy apyVar2 = str.length() > 0 ? new apy(str) : null;
            zfx.b.getClass();
            yqk.b(iyVar, apyVar, function0, ut3.H0(o7lVar, y29.G, 0.0f, 2), apyVar2, wceVar, (i2 << 3) & 896);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) ckpVar, (Object) function0, (Object) o7lVar, i, (byte) 9);
        }
    }

    public static final void i(ArrayList arrayList, vrq vrqVar, rk5 rk5Var, int i) {
        vlf vlfVar = vlf.t;
        uhl uhlVar = vrqVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(246307176);
        b1 b1Var = wceVar.a;
        boolean z = b1Var instanceof toj;
        toj tojVar = z ? (toj) b1Var : null;
        if (tojVar == null) {
            k530.f("Illegal use of PointAnnotationCluster inside unsupported composable function");
            return;
        }
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = androidx.compose.runtime.b.d(null, vlfVar);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        uhl uhlVar2 = (uhl) objO0;
        wceVar.G0(-492369756);
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = androidx.compose.runtime.b.d(null, vlfVar);
            wceVar.R0(objO1);
        }
        wceVar.w(false);
        uhl uhlVar3 = (uhl) objO1;
        if (((Boolean) ((nqw) ((rrq) ((nqw) uhlVar).getValue()).m).getValue()).booleanValue()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((esq) it.next()).a = true;
            }
        }
        Object objD = d6e.d(773894976, -492369756, wceVar);
        if (objD == pk5Var) {
            mm5 mm5Var = new mm5(isg.y(h.b, wceVar));
            wceVar.R0(mm5Var);
            objD = mm5Var;
        }
        wceVar.w(false);
        to6 to6Var = ((mm5) objD).b;
        wceVar.w(false);
        k51 k51Var = new k51(tojVar, to6Var, uhlVar2, uhlVar3, (byte) 2);
        wceVar.G0(-548224868);
        if (!z) {
            al6.s0();
            throw null;
        }
        wceVar.B0();
        if (wceVar.S) {
            wceVar.o(k51Var);
        } else {
            wceVar.U0();
        }
        h7z.f(wceVar, arrayList, va1.B);
        wceVar.G0(-252123665);
        wceVar.A0(1160515122, vrqVar);
        bsq bsqVar = (bsq) uhlVar2.getValue();
        if (bsqVar != null) {
            vrqVar.I(bsqVar, wceVar, 8);
        }
        wceVar.w(false);
        wceVar.w(false);
        wceVar.w(true);
        wceVar.w(false);
        wceVar.A0(-1979197540, wceVar.b0(wceVar.b0((rrq) ((nqw) uhlVar).getValue(), (bsq) uhlVar2.getValue()), (csq) uhlVar3.getValue()));
        if (((bsq) uhlVar2.getValue()) != null && ((csq) uhlVar3.getValue()) != null) {
            bsq bsqVar2 = (bsq) uhlVar2.getValue();
            if (bsqVar2 != null) {
                ((rrq) ((nqw) uhlVar).getValue()).a(bsqVar2, wceVar, 8);
            }
            csq csqVar = (csq) uhlVar3.getValue();
            if (csqVar != null) {
                Iterator it2 = csqVar.g.iterator();
                while (it2.hasNext()) {
                    ((lrq) it2.next()).d = ((Boolean) ((nqw) ((rrq) ((nqw) uhlVar).getValue()).m).getValue()).booleanValue();
                }
            }
        }
        wceVar.w(false);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new w41(arrayList, vrqVar, i, (byte) 11);
    }

    public static final void j(ncr ncrVar, Function0 function0, o7l o7lVar, qw2 qw2Var, rk5 rk5Var, int i) {
        qw2 qw2Var2;
        ncrVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-490036627);
        int i2 = (wceVar.h(ncrVar) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            qw2 qw2Var3 = qw2.Medium;
            k(ncrVar.a, ncrVar.b, function0, o7lVar, qw2Var3, wceVar, (i2 << 3) & 65408);
            qw2Var2 = qw2Var3;
        } else {
            wceVar.w0();
            qw2Var2 = qw2Var;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) ncrVar, function0, (Object) o7lVar, (Object) qw2Var2, i, (byte) 29);
        }
    }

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
    public static final void k(Long l, i1r i1rVar, Function0 function0, o7l o7lVar, qw2 qw2Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1975214885);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(l) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.f(qw2Var != null ? qw2Var.ordinal() : -1) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            String strD0 = uq50.d0(wceVar, R.string.navigation_menu_my_profile);
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean zH = ((i2 & 14) == 4) | wceVar.h(context);
            Object objO0 = wceVar.o0();
            m1r m1rVarA = null;
            if (zH || objO0 == qk5.a) {
                if (l != null) {
                    long jLongValue = l.longValue();
                    ri1.a.getClass();
                    objO0 = new oeg(ri1.a(context), d6e.j(jLongValue, "v3/profile_photos/", "/image"), ieg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
                } else {
                    objO0 = null;
                }
                wceVar.R0(objO0);
            }
            String str = (String) objO0;
            o7l o7lVarN = phw.n(o7lVar, qw2Var.m634getImageSizeD9Ej5fM());
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (str == null) {
                str = "";
            }
            sw2 sw2Var = new sw2(str);
            float fM634getImageSizeD9Ej5fM = qw2Var.m634getImageSizeD9Ej5fM();
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(phw.n(l7lVar, fM634getImageSizeD9Ej5fM), pwt.a);
            mx8 mx8Var = zfx.a;
            cm60.b(sw2Var, strD0, qw2Var, yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), function0, true, wceVar, ((i2 >> 6) & 896) | 196608 | ((i2 << 6) & 57344), 0);
            if (i1rVar != null) {
                i1r.Companion.getClass();
                m1rVarA = h1r.a(i1rVar);
            }
            m1r m1rVar = m1rVarA;
            if (m1rVar == null) {
                wceVar.F0(362475256);
                wceVar.w(false);
            } else {
                wceVar.F0(-1235233239);
                m1rVar.b(fk3.a.a(phw.n(l7lVar, 16.0f), jy9.k), wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p((Object) l, (Object) i1rVar, function0, o7lVar, (Object) qw2Var, i, (byte) 8);
        }
    }

    public static final void l(List list, e1i e1iVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-526865690);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(e1iVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Iterator it = list.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (((xm10) it.next()) instanceof jm10) {
                    break;
                } else {
                    i3++;
                }
            }
            Unit unit = Unit.a;
            int i4 = i2 & SyslogConstants.LOG_ALERT;
            int i5 = i2 & 896;
            boolean z = (i4 == 32) | (i5 == 256);
            Object objO0 = wceVar.o0();
            Continuation continuation = null;
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new u07(e1iVar, function1, (Continuation) null);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            boolean zF = (i4 == 32) | wceVar.f(i3) | (i5 == 256);
            Object objO1 = wceVar.o0();
            if (zF || objO1 == pk5Var) {
                x72 x72Var = new x72(i3, (Object) e1iVar, (Object) function1, continuation, (byte) 11);
                wceVar.R0(x72Var);
                objO1 = x72Var;
            }
            isg.k(wceVar, unit, (Function2) objO1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(list, e1iVar, function1, i, (byte) 8);
        }
    }

    public static final void m(g6v g6vVar, z7b z7bVar, z7b z7bVar2, Function0 function0, Function2 function2, Function2 function3, y3e y3eVar, Function1 function1, Function1 function4, Function0 function5, gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar;
        g6vVar.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        y3eVar.getClass();
        function1.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1843786771);
        int i2 = i | (wceVar2.h(g6vVar) ? 4 : 2) | (wceVar2.j(z7bVar) ? 32 : 16) | (wceVar2.j(z7bVar2) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192) | (wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(y3eVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function1) ? 8388608 : 4194304) | (wceVar2.j(function4) ? 67108864 : 33554432) | (wceVar2.j(function5) ? 536870912 : 268435456);
        if (wceVar2.t0(i2 & 1, (306783379 & i2) != 306783378)) {
            wceVar = wceVar2;
            rtu.a(null, null, szr.K(755747826, wceVar2, new zom(gh5Var, (byte) 6)), null, null, null, 0, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, szr.K(1487001643, wceVar2, new rsb(g6vVar, function0, function2, y3eVar, function1, function3, function4, function5, z7bVar, z7bVar2)), wceVar, 384, 131067);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qz5(g6vVar, z7bVar, z7bVar2, function0, function2, function3, y3eVar, function1, function4, function5, gh5Var, i);
        }
    }

    public static final void n(tfg tfgVar, x8g x8gVar, cpy cpyVar, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        Object obj;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2099634548);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.h(x8gVar) ? 32 : 16) | (wceVar.h(cpyVar) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864;
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            ia3 ia3Var = jy9.p;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarG0 = ut3.G0(o7lVarE, f, f);
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            elj eljVarV = shj.V(R.raw.navigator_finish_check_mark, wceVar, 0);
            float f2 = y29.E;
            e78.d(wceVar, phw.n(l7lVar, f2));
            e78.b(eljVarV, phw.n(phw.e(l7lVar, 1.0f), 32.0f), false, 0, null, wceVar, 48, 0, 4194300);
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlf.u.y(new bpy(R.string.navigator_finish_dialog_title), null, new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
            e78.d(wceVar, phw.g(l7lVar, f));
            wceVar.F0(1882071493);
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            for (vpm vpmVar : tfgVar.b) {
                cpy cpyVarA = vpmVar.a(wceVar);
                String strC = vpmVar.c();
                arrayList.add(new b5x(cpyVarA, dpy.f(vpmVar.getLabel()), strC != null ? new apy(strC) : null));
            }
            wceVar.w(false);
            lwi.z(isg.c0(arrayList), phw.e(l7lVar, 1.0f), wceVar, 48);
            float f3 = y29.G;
            int i3 = i2 >> 3;
            a(x8gVar, cpyVar, function0, jwo.e(l7lVar, f3, wceVar, l7lVar, 1.0f), wceVar, (i3 & 14) | 3072 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896));
            e78.d(wceVar, phw.g(l7lVar, f3));
            e78.d(wceVar, phw.g(l7lVar, y29.E));
            jy9 jy9Var = jy9.r;
            jy9Var.E(new bpy(R.string.navigator_finish_dialog_confirm), new bpy(R.string.navigator_finish_dialog_confirm), function1, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i2 >> 6) & 896) | 3072, 4080);
            wceVar = wceVar;
            zfx.b.getClass();
            e78.d(wceVar, phw.n(l7lVar, y29.C));
            jy9Var.B(new bpy(R.string.navigator_finish_dialog_cancel), new bpy(R.string.navigator_finish_dialog_cancel), function2, phw.e(l7lVar, 1.0f), null, false, false, null, 0, 0, wceVar, ((i2 >> 9) & 896) | 3072, 4080);
            wceVar.w(true);
            obj = l7lVar;
        } else {
            wceVar.w0();
            obj = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) tfgVar, (Object) x8gVar, (Object) cpyVar, (Object) function0, (Object) function1, (b4e) function2, obj, i, (byte) 8);
        }
    }

    public static final void o(ArrayList arrayList, gdb gdbVar, boolean z, Function0 function0, Function0 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        wa1 wa1Var;
        o7l o7lVar2;
        yhz yhzVar;
        Object sxsVar;
        gdbVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(147615545);
        gdb gdbVar2 = gdbVar;
        int i2 = (wceVar2.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | i | (wceVar2.h(arrayList) ? 4 : 2) | (wceVar2.h(gdbVar2) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.j(function1) ? 16384 : 8192) | (wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar2.t0(i2 & 1, (599187 & i2) != 599186)) {
            j7i j7iVar = j7i.ON_RESUME;
            int i3 = 458752 & i2;
            int i4 = i2 & 14;
            boolean z2 = (i3 == 131072) | (i4 == 4);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new gnj(function2, arrayList);
                wceVar2.R0(objO0);
            }
            d0f.h(j7iVar, null, (Function0) objO0, wceVar2, 6);
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.n);
            o7l o7lVarM = uq50.m(thj.C(phw.e(o7lVar, 1.0f), i1r.Plus, owtVarB, wceVar2), 1.0f, oy8.d.d(wceVar2), owtVarB);
            float f = y29.G;
            o7l o7lVarF0 = ut3.F0(o7lVarM, f);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var2 = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var2);
            wa1 wa1Var3 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var4 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var4);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var5 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var5);
            boolean z3 = ((i2 & 896) == 256) | (i3 == 131072) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384);
            Object objO1 = wceVar2.o0();
            if (z3 || objO1 == pk5Var) {
                wa1Var = wa1Var5;
                o7lVar2 = null;
                objO1 = new ke7((byte) 3, function0, function2, function1, z);
                wceVar2.R0(objO1);
            } else {
                wa1Var = wa1Var5;
                o7lVar2 = null;
            }
            p((i2 >> 6) & 14, wceVar2, o7lVar2, (Function0) objO1, z);
            l7l l7lVar = l7l.b;
            e78.d(wceVar2, phw.g(l7lVar, f));
            boolean z4 = true;
            x05 x05VarA2 = v05.a(new j42(y29.E, true, new b31((byte) 25)), ia3Var, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, wa1Var2);
            h7z.f(wceVar2, q2qVarP2, wa1Var3);
            u.A(iHashCode2, wceVar2, wa1Var4, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var);
            wceVar2.F0(300364200);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                yhz yhzVar2 = (yhz) it.next();
                boolean zH = (i3 == 131072 ? z4 : false) | (i4 != 4 ? false : z4) | wceVar2.h(yhzVar2) | ((i2 & SyslogConstants.LOG_ALERT) != 32 ? false : z4);
                Object objO2 = wceVar2.o0();
                if (zH || objO2 == pk5Var) {
                    yhzVar = yhzVar2;
                    sxsVar = new sxs(function2, arrayList, yhzVar, gdbVar2, (byte) 7);
                    wceVar2.R0(sxsVar);
                } else {
                    yhzVar = yhzVar2;
                    sxsVar = objO2;
                }
                waj.C(yhzVar, null, null, null, (Function0) sxsVar, wceVar2, 0, 14);
                z4 = z4;
                gdbVar2 = gdbVar;
            }
            boolean z5 = z4;
            wceVar = wceVar2;
            jwo.r(wceVar, false, z5, z5);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hg2((Object) arrayList, (Object) gdbVar, z, function0, (Object) function1, (Object) function2, (Object) o7lVar, i, (byte) 8);
        }
    }

    public static final void p(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        int i2;
        Function0 function1;
        o7l o7lVar2;
        x8g x8gVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1429877249);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.i(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function1 = function0;
            i2 |= wceVar.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            int i4 = z ? R.string.smart_downloads_see_all_content_description : R.string.smart_downloads_open_settings_on_click_label;
            l7l l7lVar = l7l.b;
            o7l o7lVarC = b.c(phw.e(l7lVar, 1.0f), false, uq50.d0(wceVar, i4), new put(0), function1, 9);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.smart_downloads_title);
            viy viyVar = viy.Size300;
            Boolean bool = Boolean.TRUE;
            vlfVar.J(bpyVar, null, null, null, viyVar, 0, 0, null, bool, null, wceVar, 100687872, 750);
            bpy bpyVar2 = new bpy(R.string.smart_downloads_subtitle);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar2, null, null, o29.d, uiyVar, 0, 0, null, bool, null, wceVar, 100687872, 0, 742);
            wceVar.w(true);
            ofj ofjVar = ofj.p;
            if (z) {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                x8gVar = bx8.k;
            } else {
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                x8gVar = fx8.F;
            }
            ofjVar.o(x8gVar, null, null, m8g.Medium, null, wceVar, 3120, 20);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xx2(z, function0, o7lVar2, i, (byte) 5);
        }
    }

    public static final void q(q7x q7xVar, o7l o7lVar, rk5 rk5Var, int i) {
        q7xVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1664257721);
        int i2 = (wceVar.h(q7xVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.G, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            fti.D(r2j.Y(q7xVar), null, wceVar, 0, 2);
            egj.O(r2j.X(q7xVar), null, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(q7xVar, o7lVar, i, (byte) 10);
        }
    }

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
    public static final void r(cm10 cm10Var, np10 np10Var, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        Function1 function3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1524078764);
        int i2 = i | (wceVar.h(cm10Var) ? 32 : 16) | (wceVar.h(np10Var) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            np10Var.getClass();
            mx8 mx8Var = zfx.a;
            Pair[] pairArr = {new Pair(Float.valueOf(0.0f), new vz4(d19.d.d(wceVar))), new Pair(Float.valueOf(0.53f), py8.d.a(wceVar, 0))};
            j39 j39Var = (j39) wceVar.n(lm5.h);
            rci rciVarN = ofj.N((Pair[]) Arrays.copyOf(pairArr, 2), 0.0f, 0.0f, 14);
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(o41.O(phw.v(phw.e(yg8.m(l7lVar, rciVarN, null, 0.0f, 6), 1.0f), 3)), 0.0f, 44.0f, 0.0f, 0.0f, 13);
            ka3 ka3Var = jy9.j;
            o7l o7lVarA = fk3.a.a(o7lVarJ0, ka3Var);
            boolean zH = wceVar.h(j39Var);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                function3 = function2;
                objO0 = new vdc(j39Var, function3, b);
                wceVar.R0(objO0);
            } else {
                function3 = function2;
            }
            o7l o7lVarR = nh60.r(o7lVarA, (Function1) objO0);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarR);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            boolean z = (i2 & 7168) == 2048;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new hv00(function1, (byte) 21);
                wceVar.R0(objO1);
            }
            p510.r(cm10Var, (Function0) objO1, ut3.G0(phw.e(l7lVar, 1.0f), 24.0f, 16.0f), wceVar, (i2 >> 3) & 14);
            wceVar.w(true);
        } else {
            function3 = function2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cmz(cm10Var, np10Var, function1, function3, i, (byte) 5);
        }
    }

    public static final void s(List list, String str, Function2 function2, rk5 rk5Var, int i) {
        list.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1959933225);
        int i2 = (wceVar.h(list) ? 4 : 2) | i | (wceVar.h(str) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (list.contains(qlo.SlopeAngleOverlay)) {
                wceVar.F0(1709901108);
                swi.i(str, function2, wceVar, (i2 >> 3) & 126);
                wceVar.w(false);
            } else {
                wceVar.F0(1709984715);
                wceVar.w(false);
            }
            if (list.contains(qlo.HillshadeOverlay)) {
                wceVar.F0(1710042933);
                nat.n(str, function2, wceVar, (i2 >> 3) & 126);
                wceVar.w(false);
            } else {
                wceVar.F0(1710125579);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) list, (Object) str, (Object) function2, i, (byte) 29);
        }
    }

    public static final void t(tfg tfgVar, Function1 function1, float f, float f2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar;
        ej10 ej10Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1404943888);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.e(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar2.h(o7lVar2) ? 16384 : 8192;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            List list = tfgVar.b;
            List list2 = tfgVar.b;
            Iterator it = list.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (((xm10) it.next()) instanceof wl10) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 == -1) {
                ej10Var = new ej10(tfgVar, i3, tfgVar, null);
            } else {
                Object obj = list2.get(i3);
                obj.getClass();
                wl10 wl10Var = (wl10) obj;
                vl10 vl10Var = new vl10(wl10Var.a, wl10Var.c);
                Iterator it2 = list2.iterator();
                int i4 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i4 = -1;
                        break;
                    }
                    xm10 xm10Var = (xm10) it2.next();
                    xm10Var.getClass();
                    if (xm10Var.equals(wl10Var)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                Pair pair = i4 == -1 ? new Pair(tfgVar, y9a.b) : new Pair(CollectionsKt.F0(i4, tfgVar), CollectionsKt.Q(i4, tfgVar));
                List list3 = (List) pair.b;
                List list4 = (List) pair.c;
                List list5 = list3;
                ej10Var = new ej10(isg.c0(CollectionsKt.s0(CollectionsKt.t0(list5, vl10Var), list4)), i3, isg.c0(list5), new Pair(vl10Var, isg.c0(list4)));
            }
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            boolean zJ = wceVar2.j(to6Var) | wceVar2.h(e1iVarA) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar2.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new lsn(to6Var, function1, e1iVarA);
                wceVar2.R0(objO1);
            }
            Function1 function2 = (Function1) objO1;
            l(ej10Var.a, e1iVarA, function1, wceVar2, (i2 << 3) & 896);
            cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, f, 7);
            boolean zH = wceVar2.h(ej10Var) | ((i2 & 7168) == 2048) | wceVar2.h(function2);
            Object objO2 = wceVar2.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new f51((Object) ej10Var, f2, (Object) function2, (byte) 6);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            p45.d(o7lVar2, e1iVarA, csoVarN, null, null, null, false, null, (Function1) objO2, wceVar, (i2 >> 12) & 14, 504);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new eo3(tfgVar, function1, f, f2, o7lVar, i, (byte) 4);
        }
    }

    public static final void u(final float f, rk5 rk5Var, final int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1991897224);
        if ((i & 6) == 0) {
            i2 = (wceVar.e(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            e78.d(wceVar, phw.g(l7l.b, f));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: gl10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iI0 = p45.i0(i | 1);
                    szi.u(f, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void v(np10 np10Var, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-30930255);
        int i2 = (wceVar.h(np10Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        byte b = 18;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            yi10 yi10Var = np10Var.a;
            if (yi10Var == null) {
                wceVar.F0(1974908313);
                wceVar.w(false);
            } else {
                wceVar.F0(1974908314);
                int i3 = i2 & SyslogConstants.LOG_ALERT;
                boolean zH = (i3 == 32) | wceVar.h(yi10Var);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = new hny((Object) function1, (Object) yi10Var, (byte) 28);
                    wceVar.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                boolean z = i3 == 32;
                Object objO1 = wceVar.o0();
                if (z || objO1 == pk5Var) {
                    objO1 = new hv00(function1, (byte) 23);
                    wceVar.R0(objO1);
                }
                coj.f(yi10Var, function0, (Function0) objO1, wceVar, 0);
                wceVar.w(false);
            }
            if (np10Var.b) {
                wceVar.F0(1975222809);
                p2j.m(function1, wceVar, (i2 >> 3) & 14);
                wceVar.w(false);
            } else {
                wceVar.F0(1975276625);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(np10Var, function1, i, b);
        }
    }

    public static final void w(tp10 tp10Var, Function1 function1, rk5 rk5Var, int i) {
        tp10Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(46626063);
        int i2 = (wceVar.h(tp10Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        byte b = 20;
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.w0();
        } else if (tp10Var.equals(op10.b)) {
            wceVar.F0(1762777595);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, ey8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hi10 hi10Var = hi10.INSTANCE;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = i3 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new hv00(function1, (byte) 19);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean z2 = i3 == 32;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new hv00(function1, b);
                wceVar.R0(objO1);
            }
            coj.f(hi10Var, function0, (Function0) objO1, wceVar, 6);
            wceVar.w(true);
            wceVar.w(false);
        } else if (tp10Var.equals(pp10.b)) {
            wceVar.F0(1763363464);
            l3j.k(k2j.NEUTRAL_400, wceVar, 54);
            wceVar.w(false);
        } else {
            if (!(tp10Var instanceof sp10)) {
                throw yjx.p(wceVar, 1857977820, false);
            }
            wceVar.F0(1763508110);
            z((sp10) tp10Var, function1, wceVar, i2 & 126);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(tp10Var, function1, i, b);
        }
    }

    public static final void x(xm10 xm10Var, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        xm10 xm10Var2;
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(470192296);
        int i2 = i | (wceVar.h(xm10Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        byte b = 18;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (xm10Var != null) {
                boolean z2 = xm10Var instanceof tl10;
                l7l l7lVar = l7l.b;
                pk5 pk5Var = qk5.a;
                if (z2) {
                    wceVar.F0(883235863);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    wceVar.F0(2002138762);
                    y29 y29Var = zfx.b;
                    y29Var.getClass();
                    float f = y29.G;
                    u(f, wceVar, 0);
                    wceVar.w(false);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    idu iduVarA = hdu.a(((tl10) xm10Var).a.toArrangement(), jy9.l, wceVar, 0);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    vlf vlfVar = vlf.j;
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    bx8 bx8Var = bx8.D;
                    a8g a8gVar = a8g.SMALL;
                    String strD0 = uq50.d0(wceVar, R.string.close_button_content_description);
                    o7l o7lVarC = u2j.C(l7lVar, "modular_upsell_close_button", wceVar);
                    boolean z3 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                    Object objO0 = wceVar.o0();
                    if (z3 || objO0 == pk5Var) {
                        objO0 = new hv00(function1, (byte) 16);
                        wceVar.R0(objO0);
                    }
                    vlfVar.r(bx8Var, strD0, "Close", o7lVarC, false, a8gVar, null, null, (Function0) objO0, wceVar, 196992, 208);
                    wceVar.w(true);
                    wceVar.F0(2002927402);
                    y29Var.getClass();
                    u(f, wceVar, 0);
                    wceVar.w(false);
                    wceVar.w(true);
                    wceVar.w(false);
                    Unit unit = Unit.a;
                    xm10Var2 = xm10Var;
                } else {
                    xm10Var2 = xm10Var;
                    z = false;
                    if (xm10Var2 instanceof wl10) {
                        wceVar.F0(883265477);
                        wl10 wl10Var = (wl10) xm10Var2;
                        e250.m(wl10Var.b, wl10Var.a, wl10Var.c, wceVar, 0);
                        wceVar.w(false);
                        Unit unit2 = Unit.a;
                    } else if (xm10Var2 instanceof vl10) {
                        wceVar.F0(883271788);
                        wceVar.w(false);
                        Unit unit3 = Unit.a;
                    } else if (xm10Var2 instanceof xl10) {
                        wceVar.F0(883273845);
                        wq60.i(((xl10) xm10Var2).a, wceVar, 0);
                        wceVar.w(false);
                        Unit unit4 = Unit.a;
                    } else if (xm10Var2 instanceof em10) {
                        wceVar.F0(883276720);
                        cpy cpyVar = ((em10) xm10Var2).a;
                        boolean z4 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                        Object objO1 = wceVar.o0();
                        if (z4 || objO1 == pk5Var) {
                            function2 = function1;
                            objO1 = new hv00(function2, (byte) 17);
                            wceVar.R0(objO1);
                        } else {
                            function2 = function1;
                        }
                        r2j.k(0, 12, wceVar, null, cpyVar, (Function0) objO1, false);
                        wceVar.w(false);
                        Unit unit5 = Unit.a;
                    } else {
                        function2 = function1;
                        if (xm10Var2 instanceof hm10) {
                            wceVar.F0(883282492);
                            hm10 hm10Var = (hm10) xm10Var2;
                            boolean z5 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                            Object objO2 = wceVar.o0();
                            if (z5 || objO2 == pk5Var) {
                                objO2 = new chy(function2, HttpConstants.CR);
                                wceVar.R0(objO2);
                            }
                            gfj.E(hm10Var, (Function1) objO2, null, wceVar, i2 & 14);
                            wceVar.w(false);
                            Unit unit6 = Unit.a;
                        } else if (xm10Var2 instanceof im10) {
                            wceVar.F0(883287682);
                            hrw.b((im10) xm10Var2, null, wceVar, i2 & 14);
                            wceVar.w(false);
                            Unit unit7 = Unit.a;
                        } else if (xm10Var2 instanceof jm10) {
                            wceVar.F0(883289918);
                            oie.m((jm10) xm10Var2, wceVar, i2 & 14);
                            wceVar.w(false);
                            Unit unit8 = Unit.a;
                        } else if (xm10Var2 instanceof dm10) {
                            wceVar.F0(883291768);
                            dm10 dm10Var = (dm10) xm10Var2;
                            boolean z6 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                            Object objO3 = wceVar.o0();
                            if (z6 || objO3 == pk5Var) {
                                objO3 = new hv00(function2, b);
                                wceVar.R0(objO3);
                            }
                            p510.r(dm10Var, (Function0) objO3, phw.e(l7lVar, 1.0f), wceVar, (i2 & 14) | 384);
                            wceVar.w(false);
                            Unit unit9 = Unit.a;
                        } else if (xm10Var2 instanceof lm10) {
                            wceVar.F0(883298335);
                            qri.t((f5w) xm10Var2, null, wceVar, i2 & 14, 2);
                            wceVar.w(false);
                            Unit unit10 = Unit.a;
                        } else if (xm10Var2 instanceof qm10) {
                            wceVar.F0(883300389);
                            bti.w((vm10) xm10Var2, phw.e(l7lVar, 1.0f), wceVar, (i2 & 14) | 48);
                            wceVar.w(false);
                            Unit unit11 = Unit.a;
                        } else if (xm10Var2 instanceof um10) {
                            wceVar.F0(883304963);
                            xvy.c((um10) xm10Var2, function2, wceVar, i2 & 126);
                            wceVar.w(false);
                            Unit unit12 = Unit.a;
                        } else if (xm10Var2 instanceof wm10) {
                            wceVar.F0(1612774513);
                            syi.y((wm10) xm10Var2, phw.v(phw.e(l7lVar, 1.0f), 3), wceVar, (i2 & 14) | 48);
                            wceVar.w(false);
                            Unit unit13 = Unit.a;
                        } else if (xm10Var2 instanceof ql10) {
                            wceVar.F0(883314665);
                            sao.a((ql10) xm10Var2, wceVar, i2 & 14);
                            wceVar.w(false);
                            Unit unit14 = Unit.a;
                        } else if (xm10Var2 instanceof ul10) {
                            wceVar.F0(883316866);
                            cm60.l((ul10) xm10Var2, null, wceVar, i2 & 14);
                            wceVar.w(false);
                            Unit unit15 = Unit.a;
                        } else if (xm10Var2 instanceof fm10) {
                            wceVar.F0(883319048);
                            baj.v((fm10) xm10Var2, null, wceVar, i2 & 14);
                            wceVar.w(false);
                            Unit unit16 = Unit.a;
                        }
                    }
                }
                function2 = function1;
            } else {
                z = false;
            }
            throw yjx.p(wceVar, 883236063, z);
        }
        function2 = function1;
        xm10Var2 = xm10Var;
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(xm10Var2, function2, i, (byte) 19);
        }
    }

    public static final void y(xm10 xm10Var, float f, gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-225227541);
        int i2 = (wceVar.h(xm10Var) ? 4 : 2) | i | (wceVar.e(f) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarQ = yg8.Q(phw.e(l7l.b, 1.0f), xm10Var.c(), new o1r((byte) 29), wceVar, 6);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarQ);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            gh5Var.invoke(wceVar, 6);
            wceVar.w(true);
            if (xm10Var.e()) {
                wceVar.F0(-1014375905);
                u(f, wceVar, (i2 >> 3) & 14);
                wceVar.w(false);
            } else {
                wceVar.F0(-1014322089);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jq3((Object) xm10Var, f, (Object) gh5Var, i, (byte) 9);
        }
    }

    public static final void z(sp10 sp10Var, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(809266399);
        int i2 = (wceVar.h(sp10Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Activity activity = (Activity) wceVar.n(s3j.a);
            sp10Var.l().getClass();
            Boolean bool = Boolean.FALSE;
            boolean zI = wceVar.i(false) | wceVar.j(activity);
            Object objO0 = wceVar.o0();
            if (zI || objO0 == qk5.a) {
                objO0 = new sno(activity, null, (byte) 29);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, bool, (Function2) objO0);
            k8 k8VarZ = sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            wceVar.F0(1204758326);
            boolean zD = szr.D(wceVar);
            wceVar.w(false);
            b39.a(k8VarZ, zD, null, szr.K(1582697749, wceVar, new hl10(sp10Var, function1)), wceVar, 3072, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hl10(sp10Var, function1, i);
        }
    }

    public boolean g0(Context context) {
        NotificationChannel notificationChannel = ((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationChannel("offline_notification_channel");
        return notificationChannel != null && notificationChannel.getImportance() == 0;
    }

    public int h0(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
    }
}
