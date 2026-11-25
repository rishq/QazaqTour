package defpackage;

import android.content.ClipDescription;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b41 extends s0f {
    public final /* synthetic */ g41 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b41(g41 g41Var) {
        super((byte) 5);
        this.i = g41Var;
    }

    @Override // defpackage.s0f
    public final void h(int i, b8 b8Var, String str, Bundle bundle) {
        this.i.j(i, b8Var, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:273:0x0633  */
    /* JADX WARN: Code duplicated, block: B:274:0x063b  */
    /* JADX WARN: Code duplicated, block: B:277:0x0646  */
    /* JADX WARN: Code duplicated, block: B:278:0x064b  */
    /* JADX WARN: Code duplicated, block: B:281:0x0656  */
    /* JADX WARN: Code duplicated, block: B:284:0x0669  */
    /* JADX WARN: Code duplicated, block: B:301:0x0690  */
    /* JADX WARN: Code duplicated, block: B:310:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:312:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:316:0x06de  */
    /* JADX WARN: Code duplicated, block: B:319:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:321:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:324:0x0714  */
    /* JADX WARN: Code duplicated, block: B:327:0x072d  */
    /* JADX WARN: Code duplicated, block: B:330:0x0745  */
    /* JADX WARN: Code duplicated, block: B:332:0x074b  */
    /* JADX WARN: Code duplicated, block: B:334:0x0759  */
    /* JADX WARN: Code duplicated, block: B:335:0x0760  */
    /* JADX WARN: Code duplicated, block: B:337:0x0763  */
    /* JADX WARN: Code duplicated, block: B:346:0x0797  */
    /* JADX WARN: Code duplicated, block: B:347:0x079a  */
    /* JADX WARN: Code duplicated, block: B:361:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:363:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:371:0x0805  */
    /* JADX WARN: Code duplicated, block: B:373:0x080b  */
    /* JADX WARN: Code duplicated, block: B:375:0x0813  */
    /* JADX WARN: Code duplicated, block: B:377:0x081a  */
    /* JADX WARN: Code duplicated, block: B:380:0x081e  */
    /* JADX WARN: Code duplicated, block: B:391:0x0853  */
    /* JADX WARN: Code duplicated, block: B:394:0x0860  */
    /* JADX WARN: Code duplicated, block: B:397:0x0881  */
    /* JADX WARN: Code duplicated, block: B:399:0x088d  */
    /* JADX WARN: Code duplicated, block: B:400:0x0893  */
    /* JADX WARN: Code duplicated, block: B:403:0x089c  */
    /* JADX WARN: Code duplicated, block: B:410:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:413:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:416:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:419:0x0903  */
    /* JADX WARN: Code duplicated, block: B:427:0x0933  */
    /* JADX WARN: Code duplicated, block: B:428:0x0940  */
    /* JADX WARN: Code duplicated, block: B:430:0x0951  */
    /* JADX WARN: Code duplicated, block: B:432:0x0960  */
    /* JADX WARN: Code duplicated, block: B:434:0x0974  */
    /* JADX WARN: Code duplicated, block: B:438:0x0980  */
    /* JADX WARN: Code duplicated, block: B:440:0x0986  */
    /* JADX WARN: Code duplicated, block: B:441:0x0988  */
    /* JADX WARN: Code duplicated, block: B:443:0x098e  */
    /* JADX WARN: Code duplicated, block: B:445:0x0994  */
    /* JADX WARN: Code duplicated, block: B:452:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:454:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:456:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:459:0x09da  */
    /* JADX WARN: Code duplicated, block: B:462:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:465:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:467:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:469:0x0a0c  */
    /* JADX WARN: Code duplicated, block: B:470:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:472:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:475:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:477:0x0a28  */
    /* JADX WARN: Code duplicated, block: B:478:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:504:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:507:0x0aa8  */
    /* JADX WARN: Code duplicated, block: B:510:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:512:0x0ac6  */
    /* JADX WARN: Code duplicated, block: B:515:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:518:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:521:0x0b10  */
    /* JADX WARN: Code duplicated, block: B:523:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:525:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:529:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:531:0x0b41  */
    /* JADX WARN: Code duplicated, block: B:533:0x0b52 A[LOOP:8: B:532:0x0b50->B:533:0x0b52, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:536:0x0b6d  */
    /* JADX WARN: Code duplicated, block: B:538:0x0b84  */
    /* JADX WARN: Code duplicated, block: B:540:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:543:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:547:0x0bd0 A[LOOP:10: B:546:0x0bce->B:547:0x0bd0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:548:0x0bf1  */
    /* JADX WARN: Code duplicated, block: B:550:0x0bfb A[LOOP:11: B:549:0x0bf9->B:550:0x0bfb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:552:0x0c25  */
    /* JADX WARN: Code duplicated, block: B:556:0x0c48  */
    /* JADX WARN: Code duplicated, block: B:558:0x0c52  */
    /* JADX WARN: Code duplicated, block: B:559:0x0c58  */
    /* JADX WARN: Code duplicated, block: B:561:0x0c65  */
    /* JADX WARN: Code duplicated, block: B:569:0x0c8e  */
    /* JADX WARN: Code duplicated, block: B:603:0x0801 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x07fc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0ba6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0977 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x002e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r5v120, types: [y9a] */
    /* JADX WARN: Type inference failed for: r5v121, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v128, types: [java.util.ArrayList] */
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
    @Override // defpackage.s0f
    public final b8 o(int i) {
        AccessibilityManager accessibilityManager;
        yvw yvwVar;
        AccessibilityNodeInfo accessibilityNodeInfo;
        civ civVar;
        nhl nhlVar;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        hgl hglVar;
        put putVar;
        Resources resources;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        put putVar2;
        int i2;
        g41 g41Var;
        boolean z;
        civ civVarL;
        boolean z2;
        j7 j7Var;
        j7 j7Var2;
        j7 j7Var3;
        String strT;
        ArrayList arrayList;
        CharSequence charSequenceG;
        cfr cfrVar;
        dz4 dz4Var;
        ArrayList arrayList2;
        boolean zL;
        int size;
        int size2;
        List listJ;
        int size3;
        int i3;
        civ civVar2;
        byu byuVar;
        byu byuVar2;
        boolean z3;
        int iD;
        Bundle bundle;
        a41 a41Var;
        int iD2;
        String str;
        b8 b8Var;
        ra1 ra1VarV;
        ra1 ra1VarV2;
        j7 j7Var4;
        j7 j7Var5;
        j7 j7Var6;
        liv livVar;
        List list;
        yvw yvwVar2;
        int i4;
        ugl uglVarA;
        yvw yvwVar3;
        int size4;
        int i5;
        ugl uglVar;
        igl iglVar;
        int[] iArr;
        int i6;
        ArrayList arrayList3;
        int size5;
        int i7;
        int size6;
        int i8;
        r47 r47Var;
        String str2;
        int iD3;
        Object objG;
        bvh bvhVar;
        v7 v7Var;
        v7 v7Var2;
        Object objG2;
        j7 j7Var7;
        float f;
        pr4 pr4Var;
        liv livVar2;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        j7 j7Var8;
        String str3;
        List list2;
        bvh bvhVarW;
        whv whvVarY;
        boolean zF;
        Object objG3;
        whv whvVarY2;
        j7 j7Var9;
        j7 j7Var10;
        j7 j7Var11;
        j7 j7Var12;
        ClipDescription primaryClipDescription;
        boolean zHasMimeType;
        boolean z4;
        boolean z5;
        boolean zBooleanValue;
        ?? arrayList4;
        int i9;
        boolean zF2;
        civ civVarB;
        int i10;
        g41 g41Var2 = this.i;
        AccessibilityManager accessibilityManager2 = g41Var2.h;
        a41 a41Var2 = g41Var2.e;
        if (a41Var2.getComposeViewContext().l().getLifecycle().b() == k7i.DESTROYED) {
            if (accessibilityManager2.isEnabled()) {
                b8Var = null;
            } else {
                b8Var = new b8(AccessibilityNodeInfo.obtain());
            }
            g41Var = g41Var2;
        } else {
            eiv eivVar = (eiv) g41Var2.s().b(i);
            if (eivVar == null) {
                if (accessibilityManager2.isEnabled()) {
                    b8Var = null;
                } else {
                    b8Var = new b8(AccessibilityNodeInfo.obtain());
                }
                g41Var = g41Var2;
            } else {
                civ civVarB2 = eivVar.b();
                whv whvVarK = civVarB2.k();
                bvh bvhVar2 = civVarB2.c;
                Object objG4 = whvVarK.b.g(hiv.o);
                if (objG4 == null) {
                    objG4 = null;
                }
                boolean zF3 = Intrinsics.f(objG4, Boolean.TRUE);
                if (!zF3 || u8o.J(accessibilityManager2)) {
                    AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    b8 b8Var2 = new b8(accessibilityNodeInfoObtain);
                    if (Build.VERSION.SDK_INT >= 34) {
                        x7.f(accessibilityNodeInfoObtain, zF3);
                    } else {
                        Bundle extras = accessibilityNodeInfoObtain.getExtras();
                        if (extras != null) {
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (zF3 ? 64 : 0) | (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-65)));
                        }
                    }
                    if (i == -1) {
                        Object parentForAccessibility = a41Var2.getParentForAccessibility();
                        View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                        b8Var2.b = -1;
                        accessibilityNodeInfoObtain.setParent(view);
                    } else {
                        civ civVarL2 = civVarB2.l();
                        Integer numValueOf = civVarL2 != null ? Integer.valueOf(civVarL2.f) : null;
                        if (numValueOf == null) {
                            gmg.c("semanticsNode " + i + " has null parent");
                            lr6.f();
                            return null;
                        }
                        int iIntValue = numValueOf.intValue();
                        if (iIntValue == a41Var2.getSemanticsOwner().a().f) {
                            iIntValue = -1;
                        }
                        b8Var2.b = iIntValue;
                        accessibilityNodeInfoObtain.setParent(a41Var2, iIntValue);
                    }
                    b8Var2.c = i;
                    accessibilityNodeInfoObtain.setSource(a41Var2, i);
                    accessibilityNodeInfoObtain.setBoundsInScreen(g41Var2.k(eivVar));
                    igl iglVar2 = g41.O;
                    hgl hglVar2 = g41Var2.K;
                    yvw yvwVar4 = g41Var2.t;
                    Resources resources2 = a41Var2.getContext().getResources();
                    b8Var2.h("android.view.View");
                    whv whvVar = civVarB2.d;
                    nhl nhlVar2 = whvVar.b;
                    if (nhlVar2.c(hiv.G)) {
                        b8Var2.h("android.widget.EditText");
                    }
                    if (nhlVar2.c(hiv.C)) {
                        b8Var2.h("android.widget.TextView");
                    }
                    Object objG5 = nhlVar2.g(hiv.z);
                    if (objG5 == null) {
                        objG5 = null;
                    }
                    put putVar3 = (put) objG5;
                    if (putVar3 != null) {
                        int i11 = putVar3.a;
                        if (civVarB2.n()) {
                            accessibilityManager = accessibilityManager2;
                            i10 = 4;
                            yvwVar = yvwVar4;
                        } else {
                            accessibilityManager = accessibilityManager2;
                            i10 = 4;
                            yvwVar = yvwVar4;
                            if (civ.j(4, civVarB2).isEmpty()) {
                            }
                            Unit unit = Unit.a;
                        }
                        if (i11 == i10) {
                            accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources2.getString(R.string.tab));
                        } else if (i11 == 2) {
                            accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources2.getString(R.string.switch_role));
                        } else {
                            String strZ = qri.Z(i11);
                            if (i11 != 5 || civVarB2.p() || whvVar.d) {
                                b8Var2.h(strZ);
                            }
                        }
                        Unit unit2 = Unit.a;
                    } else {
                        accessibilityManager = accessibilityManager2;
                        yvwVar = yvwVar4;
                    }
                    accessibilityNodeInfoObtain.setPackageName(a41Var2.getContext().getPackageName());
                    accessibilityNodeInfoObtain.setImportantForAccessibility(b0f.y(civVarB2));
                    boolean zJ = u8o.J(accessibilityManager);
                    List listJ2 = civ.j(4, civVarB2);
                    int size7 = listJ2.size();
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        accessibilityNodeInfo = b8Var2.a;
                        if (i12 >= size7) {
                            break;
                        }
                        int i14 = i12;
                        civ civVar3 = (civ) listJ2.get(i12);
                        int i15 = size7;
                        kug kugVarS = g41Var2.s();
                        List list3 = listJ2;
                        int i16 = civVar3.f;
                        if (kugVarS.a(i16)) {
                            ra1 ra1Var = a41Var2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(civVar3.c);
                            if (i16 != -1) {
                                if (ra1Var != null) {
                                    accessibilityNodeInfo.addChild(ra1Var);
                                } else {
                                    eiv eivVar2 = (eiv) g41Var2.s().b(i16);
                                    if (eivVar2 == null || (civVarB = eivVar2.b()) == null) {
                                        zF2 = false;
                                    } else {
                                        Object objG6 = civVarB.k().b.g(hiv.o);
                                        if (objG6 == null) {
                                            objG6 = null;
                                        }
                                        zF2 = Intrinsics.f(objG6, Boolean.TRUE);
                                    }
                                    if (zJ || !zF2) {
                                        accessibilityNodeInfo.addChild(a41Var2, i16);
                                    }
                                }
                                hglVar2.f(i16, i13);
                                i13++;
                            }
                        }
                        i12 = i14 + 1;
                        size7 = i15;
                        listJ2 = list3;
                    }
                    if (i == g41Var2.l) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        b8Var2.b(v7.j);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        b8Var2.b(v7.i);
                    }
                    vf1 vf1VarW = ln1.W(civVarB2);
                    if (vf1VarW != null) {
                        a41Var2.getFontFamilyResolver();
                        j39 density = a41Var2.getDensity();
                        c9j c9jVar = g41Var2.G;
                        String str4 = vf1VarW.c;
                        SpannableString spannableString2 = new SpannableString(str4);
                        ArrayList arrayList5 = vf1VarW.d;
                        if (arrayList5 != null) {
                            int size8 = arrayList5.size();
                            int i17 = 0;
                            while (i17 < size8) {
                                int i18 = i17;
                                uf1 uf1Var = (uf1) arrayList5.get(i17);
                                int i19 = size8;
                                nvw nvwVar = (nvw) uf1Var.a;
                                ArrayList arrayList6 = arrayList5;
                                int i20 = uf1Var.b;
                                int i21 = uf1Var.c;
                                hgl hglVar3 = hglVar2;
                                put putVar4 = putVar3;
                                Resources resources3 = resources2;
                                long jE = nvwVar.a.e();
                                AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfo;
                                AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfoObtain;
                                long j = nvwVar.b;
                                grd grdVar = nvwVar.c;
                                crd crdVar = nvwVar.d;
                                xly xlyVar = nvwVar.j;
                                w7j w7jVar = nvwVar.k;
                                civ civVar4 = civVarB2;
                                nhl nhlVar3 = nhlVar2;
                                long j2 = nvwVar.l;
                                ujy ujyVar = nvwVar.m;
                                wly l05Var = nvwVar.a;
                                c9j c9jVar2 = c9jVar;
                                long jE2 = l05Var.e();
                                int i22 = vz4.k;
                                if (!l610.a(jE, jE2)) {
                                    l05Var = jE != 16 ? new l05(jE) : jy9.I;
                                }
                                yg8.W(spannableString2, l05Var.e(), i20, i21);
                                SpannableString spannableString3 = spannableString2;
                                yg8.X(spannableString3, j, density, i20, i21);
                                if (grdVar == null && crdVar == null) {
                                    i9 = 33;
                                } else {
                                    i9 = 33;
                                    spannableString3.setSpan(new StyleSpan(ml6.F(crdVar != null ? crdVar.a : 0, grdVar == null ? grd.h : grdVar)), i20, i21, 33);
                                }
                                if (ujyVar != null) {
                                    int i23 = ujyVar.a;
                                    if ((i23 | 1) == i23) {
                                        spannableString3.setSpan(new UnderlineSpan(), i20, i21, i9);
                                    }
                                    if ((i23 | 2) == i23) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i20, i21, i9);
                                    }
                                }
                                if (xlyVar != null) {
                                    spannableString3.setSpan(new ScaleXSpan(xlyVar.a), i20, i21, i9);
                                }
                                yg8.Y(spannableString3, w7jVar, i20, i21);
                                if (j2 != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(uq50.g0(j2)), i20, i21, i9);
                                }
                                spannableString2 = spannableString3;
                                i17 = i18 + 1;
                                size8 = i19;
                                arrayList5 = arrayList6;
                                hglVar2 = hglVar3;
                                resources2 = resources3;
                                putVar3 = putVar4;
                                accessibilityNodeInfo = accessibilityNodeInfo6;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo7;
                                civVarB2 = civVar4;
                                nhlVar2 = nhlVar3;
                                c9jVar = c9jVar2;
                            }
                        }
                        civVar = civVarB2;
                        nhlVar = nhlVar2;
                        c9j c9jVar3 = c9jVar;
                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                        accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                        hglVar = hglVar2;
                        SpannableString spannableString4 = spannableString2;
                        putVar = putVar3;
                        resources = resources2;
                        int length = str4.length();
                        List list4 = vf1VarW.b;
                        if (list4 != null) {
                            arrayList4 = new ArrayList(list4.size());
                            int size9 = list4.size();
                            for (int i24 = 0; i24 < size9; i24++) {
                                Object obj = list4.get(i24);
                                uf1 uf1Var2 = (uf1) obj;
                                if ((uf1Var2.a instanceof ze20) && wf1.b(0, length, uf1Var2.b, uf1Var2.c)) {
                                    arrayList4.add(obj);
                                }
                            }
                        } else {
                            arrayList4 = y9a.b;
                        }
                        arrayList4.getClass();
                        int size10 = ((Collection) arrayList4).size();
                        for (int i25 = 0; i25 < size10; i25++) {
                            uf1 uf1Var3 = (uf1) arrayList4.get(i25);
                            spannableString4.setSpan(bti.g0((ze20) uf1Var3.a), uf1Var3.b, uf1Var3.c, 33);
                        }
                        List listB = vf1VarW.b(0, str4.length());
                        int size11 = listB.size();
                        int i26 = 0;
                        while (i26 < size11) {
                            uf1 uf1Var4 = (uf1) listB.get(i26);
                            aq10 aq10Var = (aq10) uf1Var4.a;
                            int i27 = uf1Var4.b;
                            int i28 = uf1Var4.c;
                            c9j c9jVar4 = c9jVar3;
                            WeakHashMap weakHashMap = (WeakHashMap) c9jVar4.c;
                            Object uRLSpan = weakHashMap.get(aq10Var);
                            if (uRLSpan == null) {
                                uRLSpan = new URLSpan(aq10Var.a());
                                weakHashMap.put(aq10Var, uRLSpan);
                            }
                            spannableString4.setSpan((URLSpan) uRLSpan, i27, i28, 33);
                            i26++;
                            c9jVar3 = c9jVar4;
                        }
                        c9j c9jVar5 = c9jVar3;
                        List listA = vf1VarW.a(str4.length());
                        int size12 = listA.size();
                        for (int i29 = 0; i29 < size12; i29++) {
                            uf1 uf1Var5 = (uf1) listA.get(i29);
                            int i30 = uf1Var5.b;
                            Object obj2 = uf1Var5.a;
                            int i31 = uf1Var5.c;
                            if (i30 != i31) {
                                idi idiVar = (idi) obj2;
                                if (idiVar instanceof hdi) {
                                    obj2.getClass();
                                    hdi hdiVar = (hdi) obj2;
                                    uf1 uf1Var6 = new uf1(i30, i31, hdiVar);
                                    WeakHashMap weakHashMap2 = (WeakHashMap) c9jVar5.d;
                                    Object uRLSpan2 = weakHashMap2.get(uf1Var6);
                                    if (uRLSpan2 == null) {
                                        uRLSpan2 = new URLSpan(hdiVar.c());
                                        weakHashMap2.put(uf1Var6, uRLSpan2);
                                    }
                                    spannableString4.setSpan((URLSpan) uRLSpan2, i30, i31, 33);
                                } else {
                                    WeakHashMap weakHashMap3 = (WeakHashMap) c9jVar5.e;
                                    Object z15Var = weakHashMap3.get(uf1Var5);
                                    if (z15Var == null) {
                                        z15Var = new z15(idiVar);
                                        weakHashMap3.put(uf1Var5, z15Var);
                                    }
                                    spannableString4.setSpan((ClickableSpan) z15Var, i30, i31, 33);
                                }
                            }
                        }
                        spannableString = (SpannableString) g41.P(spannableString4);
                    } else {
                        g41Var2 = g41Var2;
                        civVar = civVarB2;
                        nhlVar = nhlVar2;
                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                        accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                        hglVar = hglVar2;
                        putVar = putVar3;
                        resources = resources2;
                        spannableString = null;
                    }
                    b8Var2.m(spannableString);
                    liv livVar3 = hiv.M;
                    nhl nhlVar4 = nhlVar;
                    if (nhlVar4.c(livVar3)) {
                        accessibilityNodeInfo5 = accessibilityNodeInfo3;
                        accessibilityNodeInfo5.setContentInvalid(true);
                        Object objG7 = nhlVar4.g(livVar3);
                        if (objG7 == null) {
                            objG7 = null;
                        }
                        accessibilityNodeInfo4 = accessibilityNodeInfo2;
                        accessibilityNodeInfo4.setError((CharSequence) objG7);
                    } else {
                        accessibilityNodeInfo4 = accessibilityNodeInfo2;
                        accessibilityNodeInfo5 = accessibilityNodeInfo3;
                    }
                    Resources resources4 = resources;
                    civ civVar5 = civVar;
                    String strV = ln1.V(civVar5, resources4);
                    if (Build.VERSION.SDK_INT >= 30) {
                        p0n.j(accessibilityNodeInfo4, strV);
                    } else {
                        accessibilityNodeInfo4.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strV);
                    }
                    accessibilityNodeInfo4.setCheckable(ln1.U(civVar5));
                    Object objG8 = nhlVar4.g(hiv.K);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    bxy bxyVar = (bxy) objG8;
                    if (bxyVar != null) {
                        if (bxyVar == bxy.On) {
                            accessibilityNodeInfo4.setChecked(true);
                        } else if (bxyVar == bxy.Off) {
                            accessibilityNodeInfo4.setChecked(false);
                        }
                        Unit unit3 = Unit.a;
                    }
                    Object objG9 = nhlVar4.g(hiv.J);
                    if (objG9 == null) {
                        objG9 = null;
                    }
                    Boolean bool = (Boolean) objG9;
                    if (bool != null) {
                        boolean zBooleanValue2 = bool.booleanValue();
                        if (putVar == null) {
                            putVar2 = putVar;
                            i2 = 4;
                        } else {
                            putVar2 = putVar;
                            i2 = 4;
                            if (putVar2.a == 4) {
                                accessibilityNodeInfo4.setSelected(zBooleanValue2);
                            }
                            Unit unit4 = Unit.a;
                        }
                        accessibilityNodeInfo4.setChecked(zBooleanValue2);
                        Unit unit5 = Unit.a;
                    } else {
                        putVar2 = putVar;
                        i2 = 4;
                    }
                    if (!whvVar.d || civ.j(i2, civVar5).isEmpty()) {
                        Object objG10 = nhlVar4.g(hiv.a);
                        if (objG10 == null) {
                            objG10 = null;
                        }
                        List list5 = (List) objG10;
                        b8Var2.k(list5 != null ? (String) CollectionsKt.firstOrNull(list5) : null);
                    }
                    String str5 = (String) eo1.y(whvVar, hiv.A);
                    if (str5 != null) {
                        civ civVarL3 = civVar5;
                        while (true) {
                            if (civVarL3 == null) {
                                zBooleanValue = false;
                                break;
                            }
                            whv whvVar2 = civVarL3.d;
                            liv livVar4 = iiv.a;
                            if (whvVar2.b.c(livVar4)) {
                                zBooleanValue = ((Boolean) whvVar2.k(livVar4)).booleanValue();
                                break;
                            }
                            civVarL3 = civVarL3.l();
                        }
                        if (zBooleanValue) {
                            accessibilityNodeInfo5.setViewIdResourceName(str5);
                        }
                    }
                    if (((Unit) eo1.y(whvVar, hiv.h)) != null) {
                        accessibilityNodeInfo4.setHeading(true);
                        Unit unit6 = Unit.a;
                    }
                    if (((Unit) eo1.y(whvVar, hiv.i)) != null) {
                        b8Var2.n();
                        Unit unit7 = Unit.a;
                    }
                    if (i != -1) {
                        int iD4 = hglVar.d(civVar5.f);
                        if (iD4 != -1) {
                            accessibilityNodeInfo5.setDrawingOrder(iD4);
                            Unit unit8 = Unit.a;
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    accessibilityNodeInfo5.setPassword(nhlVar4.c(hiv.L));
                    Object objY = eo1.y(whvVar, hiv.O);
                    Boolean bool2 = Boolean.TRUE;
                    accessibilityNodeInfo5.setEditable(Intrinsics.f(objY, bool2));
                    Integer num = (Integer) eo1.y(whvVar, hiv.P);
                    accessibilityNodeInfo4.setMaxTextLength(num != null ? num.intValue() : -1);
                    accessibilityNodeInfo4.setEnabled(ln1.N(civVar5));
                    liv livVar5 = hiv.l;
                    accessibilityNodeInfo4.setFocusable(nhlVar4.c(livVar5));
                    if (accessibilityNodeInfo5.isFocusable()) {
                        accessibilityNodeInfo4.setFocused(((Boolean) whvVar.k(livVar5)).booleanValue());
                        if (accessibilityNodeInfo5.isFocused()) {
                            b8Var2.a(2);
                            g41Var = g41Var2;
                            g41Var.m = i;
                        } else {
                            g41Var = g41Var2;
                            z = true;
                            b8Var2.a(1);
                        }
                        accessibilityNodeInfo4.setVisibleToUser(b0f.x(civVar5) ^ z);
                        if (civVar5.n()) {
                            civVarL = civVar5.l();
                            civVarL.getClass();
                        } else {
                            civVarL = civVar5;
                        }
                        if (civVarL.m().g()) {
                            z2 = false;
                            accessibilityNodeInfo4.setVisibleToUser(false);
                        } else {
                            z2 = false;
                        }
                        if (((iri) eo1.y(whvVar, hiv.k)) != null) {
                            accessibilityNodeInfo5.setLiveRegion(1);
                            Unit unit9 = Unit.a;
                        }
                        accessibilityNodeInfo4.setClickable(z2);
                        j7Var = (j7) eo1.y(whvVar, vhv.b);
                        if (j7Var != null) {
                            boolean zF4 = Intrinsics.f(eo1.y(whvVar, hiv.J), bool2);
                            z4 = (putVar2 == null && putVar2.a == 4) || (putVar2 != null && putVar2.a == 3);
                            if (z4 || (z4 && !zF4)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            accessibilityNodeInfo4.setClickable(z5);
                            if (ln1.N(civVar5) && accessibilityNodeInfo5.isClickable()) {
                                b8Var2.b(new v7(16, j7Var.a));
                            }
                            Unit unit10 = Unit.a;
                        }
                        accessibilityNodeInfo4.setLongClickable(false);
                        j7Var2 = (j7) eo1.y(whvVar, vhv.c);
                        if (j7Var2 != null) {
                            accessibilityNodeInfo4.setLongClickable(true);
                            if (ln1.N(civVar5)) {
                                b8Var2.b(new v7(32, j7Var2.a));
                            }
                            Unit unit11 = Unit.a;
                        }
                        j7Var3 = (j7) eo1.y(whvVar, vhv.q);
                        if (j7Var3 != null) {
                            b8Var2.b(new v7(16384, j7Var3.a));
                            Unit unit12 = Unit.a;
                        }
                        if (ln1.N(civVar5)) {
                            j7Var9 = (j7) eo1.y(whvVar, vhv.k);
                            if (j7Var9 != null) {
                                b8Var2.b(new v7(2097152, j7Var9.a));
                                Unit unit13 = Unit.a;
                            }
                            j7Var10 = (j7) eo1.y(whvVar, vhv.p);
                            if (j7Var10 != null) {
                                b8Var2.b(new v7(android.R.id.accessibilityActionImeEnter, j7Var10.a));
                                Unit unit14 = Unit.a;
                            }
                            j7Var11 = (j7) eo1.y(whvVar, vhv.r);
                            if (j7Var11 != null) {
                                b8Var2.b(new v7(AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM, j7Var11.a));
                                Unit unit15 = Unit.a;
                            }
                            j7Var12 = (j7) eo1.y(whvVar, vhv.s);
                            if (j7Var12 != null) {
                                if (accessibilityNodeInfo5.isFocused()) {
                                    primaryClipDescription = a41Var2.m6getClipboardManager().a().getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        b8Var2.b(new v7(32768, j7Var12.a));
                                    }
                                }
                                Unit unit16 = Unit.a;
                            }
                        }
                        strT = g41.t(civVar5);
                        if (strT != null && strT.length() != 0) {
                            accessibilityNodeInfo5.setTextSelection(g41Var.r(civVar5), g41Var.q(civVar5));
                            j7Var8 = (j7) eo1.y(whvVar, vhv.j);
                            if (j7Var8 != null) {
                                str3 = j7Var8.a;
                            } else {
                                str3 = null;
                            }
                            b8Var2.b(new v7(131072, str3));
                            b8Var2.a(256);
                            b8Var2.a(512);
                            accessibilityNodeInfo4.setMovementGranularities(11);
                            list2 = (List) eo1.y(whvVar, hiv.a);
                            if ((list2 != null || list2.isEmpty()) && nhlVar4.c(vhv.a) && (!nhlVar4.c(hiv.G) || Intrinsics.f(eo1.y(whvVar, livVar5), bool2))) {
                                bvhVarW = bvhVar2.w();
                                while (true) {
                                    if (bvhVarW == null) {
                                        bvhVarW = null;
                                        break;
                                    }
                                    whvVarY2 = bvhVarW.y();
                                    if (whvVarY2 == null && whvVarY2.d) {
                                        if (whvVarY2.b.c(hiv.G)) {
                                            break;
                                        }
                                    }
                                    bvhVarW = bvhVarW.w();
                                }
                                if (bvhVarW == null) {
                                    accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                } else {
                                    whvVarY = bvhVarW.y();
                                    if (whvVarY != null) {
                                        objG3 = whvVarY.b.g(livVar5);
                                        if (objG3 == null) {
                                            objG3 = null;
                                        }
                                        zF = Intrinsics.f(objG3, bool2);
                                    } else {
                                        zF = false;
                                    }
                                    if (zF) {
                                        accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceG = b8Var2.g();
                        if (charSequenceG != null && charSequenceG.length() != 0 && nhlVar4.c(vhv.a)) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (nhlVar4.c(hiv.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (nhlVar4.c(hiv.Q)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        accessibilityNodeInfo5.setAvailableExtraData(arrayList);
                        cfrVar = (cfr) eo1.y(whvVar, hiv.c);
                        if (cfrVar != null) {
                            f = cfrVar.a;
                            pr4Var = cfrVar.b;
                            livVar2 = vhv.i;
                            if (nhlVar4.c(livVar2)) {
                                b8Var2.h("android.widget.SeekBar");
                            } else {
                                b8Var2.h("android.widget.ProgressBar");
                            }
                            if (cfrVar != cfr.d) {
                                accessibilityNodeInfo5.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) pr4Var.f()).floatValue(), ((Number) pr4Var.l()).floatValue(), f));
                            }
                            if (nhlVar4.c(livVar2) && ln1.N(civVar5)) {
                                fFloatValue = ((Number) pr4Var.l()).floatValue();
                                fFloatValue2 = ((Number) pr4Var.f()).floatValue();
                                if (fFloatValue < fFloatValue2) {
                                    fFloatValue = fFloatValue2;
                                }
                                if (f < fFloatValue) {
                                    b8Var2.b(v7.k);
                                }
                                fFloatValue3 = ((Number) pr4Var.f()).floatValue();
                                fFloatValue4 = ((Number) pr4Var.l()).floatValue();
                                if (fFloatValue3 > fFloatValue4) {
                                    fFloatValue3 = fFloatValue4;
                                }
                                if (f > fFloatValue3) {
                                    b8Var2.b(v7.l);
                                }
                            }
                        }
                        if (ln1.N(civVar5) && (j7Var7 = (j7) eo1.y(whvVar, vhv.i)) != null) {
                            b8Var2.b(new v7(android.R.id.accessibilityActionSetProgress, j7Var7.a));
                        }
                        dz4Var = (dz4) eo1.y(civVar5.k(), hiv.f);
                        if (dz4Var != null) {
                            b8Var2.i(a8.a(dz4Var.a, dz4Var.b, 0));
                        } else {
                            arrayList2 = new ArrayList();
                            if (eo1.y(civVar5.k(), hiv.e) != null) {
                                listJ = civ.j(4, civVar5);
                                size3 = listJ.size();
                                for (i3 = 0; i3 < size3; i3++) {
                                    civVar2 = (civ) listJ.get(i3);
                                    if (civVar2.k().b.c(hiv.J)) {
                                        arrayList2.add(civVar2);
                                    }
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                zL = bb20.l(arrayList2);
                                if (zL) {
                                    size = 1;
                                } else {
                                    size = arrayList2.size();
                                }
                                if (zL) {
                                    size2 = arrayList2.size();
                                } else {
                                    size2 = 1;
                                }
                                b8Var2.i(a8.a(size, size2, 0));
                            }
                        }
                        bb20.A0(b8Var2, civVar5);
                        byuVar = (byu) eo1.y(whvVar, hiv.v);
                        j7 j7Var13 = (j7) eo1.y(whvVar, vhv.d);
                        if (byuVar != null && j7Var13 != null) {
                            objG = civVar5.k().b.g(hiv.f);
                            if (objG == null) {
                                objG = null;
                            }
                            if (objG == null) {
                                objG2 = civVar5.k().b.g(hiv.e);
                                if (objG2 == null) {
                                    objG2 = null;
                                }
                                if (objG2 == null) {
                                    b8Var2.h("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) byuVar.b.invoke()).floatValue() > 0.0f) {
                                b8Var2.l(true);
                            }
                            if (ln1.N(civVar5)) {
                                if (g41.z(byuVar)) {
                                    b8Var2.b(v7.k);
                                    bvhVar = bvhVar2;
                                    if (bvhVar.A == huh.Rtl) {
                                        v7Var2 = v7.q;
                                    } else {
                                        v7Var2 = v7.s;
                                    }
                                    b8Var2.b(v7Var2);
                                } else {
                                    bvhVar = bvhVar2;
                                }
                                if (g41.y(byuVar)) {
                                    b8Var2.b(v7.l);
                                    if (bvhVar.A == huh.Rtl) {
                                        v7Var = v7.s;
                                    } else {
                                        v7Var = v7.q;
                                    }
                                    b8Var2.b(v7Var);
                                }
                            }
                        }
                        byuVar2 = (byu) eo1.y(whvVar, hiv.w);
                        if (byuVar2 != null || j7Var13 == null) {
                            z3 = true;
                        } else {
                            Object objG11 = civVar5.k().b.g(hiv.f);
                            if (objG11 == null) {
                                objG11 = null;
                            }
                            if (objG11 == null) {
                                Object objG12 = civVar5.k().b.g(hiv.e);
                                if (objG12 == null) {
                                    objG12 = null;
                                }
                                if (objG12 == null) {
                                    b8Var2.h("android.widget.ScrollView");
                                }
                            }
                            z3 = true;
                            if (((Number) byuVar2.b.invoke()).floatValue() > 0.0f) {
                                b8Var2.l(true);
                            }
                            if (ln1.N(civVar5)) {
                                if (g41.z(byuVar2)) {
                                    b8Var2.b(v7.k);
                                    b8Var2.b(v7.r);
                                }
                                if (g41.y(byuVar2)) {
                                    b8Var2.b(v7.l);
                                    b8Var2.b(v7.p);
                                }
                            }
                        }
                        if (Build.VERSION.SDK_INT >= 29) {
                            cn1.g(b8Var2, civVar5);
                        }
                        accessibilityNodeInfo4.setPaneTitle((CharSequence) eo1.y(whvVar, hiv.d));
                        if (ln1.N(civVar5)) {
                            j7Var4 = (j7) eo1.y(whvVar, vhv.t);
                            if (j7Var4 != null) {
                                b8Var2.b(new v7(262144, j7Var4.a));
                                Unit unit17 = Unit.a;
                            }
                            j7Var5 = (j7) eo1.y(whvVar, vhv.u);
                            if (j7Var5 != null) {
                                b8Var2.b(new v7(524288, j7Var5.a));
                                Unit unit18 = Unit.a;
                            }
                            j7Var6 = (j7) eo1.y(whvVar, vhv.v);
                            if (j7Var6 != null) {
                                b8Var2.b(new v7(ByteChannelKt.CHANNEL_MAX_SIZE, j7Var6.a));
                                Unit unit19 = Unit.a;
                            }
                            livVar = vhv.x;
                            if (whvVar.b.c(vhv.x)) {
                                list = (List) whvVar.k(livVar);
                                if (list.size() < iglVar2.b) {
                                    k530.f(d6e.q(new StringBuilder("Can't have more than "), " custom actions for one widget", iglVar2.b));
                                    return null;
                                }
                                i4 = 0;
                                yvwVar2 = new yvw(0);
                                uglVarA = ign.a();
                                yvwVar3 = yvwVar;
                                if (yvwVar3.b) {
                                    ut3.q0(yvwVar3);
                                }
                                if (ln1.m(yvwVar3.e, i, yvwVar3.c) < 0) {
                                    z3 = false;
                                }
                                if (z3) {
                                    uglVar = (ugl) ut3.h0(yvwVar3, i);
                                    iglVar = new igl();
                                    iArr = iglVar2.a;
                                    for (i6 = iglVar2.b; i4 < i6; i6 = i6) {
                                        iglVar.b(iArr[i4]);
                                        i4++;
                                    }
                                    arrayList3 = new ArrayList();
                                    size5 = list.size();
                                    i7 = 0;
                                    while (i7 < size5) {
                                        int i32 = size5;
                                        r47Var = (r47) list.get(i7);
                                        uglVar.getClass();
                                        int i33 = i7;
                                        str2 = r47Var.a;
                                        if (uglVar.d(str2) >= 0) {
                                            iD3 = uglVar.d(str2);
                                            if (iD3 >= 0) {
                                                tsi.O("There is no key " + ((Object) str2) + " in the map");
                                                throw null;
                                            }
                                            int i34 = uglVar.c[iD3];
                                            yvwVar2.c(i34, str2);
                                            uglVarA.g(i34, str2);
                                            iglVar.g(i34);
                                            b8Var2.b(new v7(i34, str2));
                                            Unit unit20 = Unit.a;
                                        } else {
                                            arrayList3.add(r47Var);
                                        }
                                        i7 = i33 + 1;
                                        size5 = i32;
                                        uglVar = uglVar;
                                    }
                                    i8 = 0;
                                    for (size6 = arrayList3.size(); i8 < size6; size6 = size6) {
                                        r47 r47Var2 = (r47) arrayList3.get(i8);
                                        int iE = iglVar.e(i8);
                                        String str6 = r47Var2.a;
                                        yvwVar2.c(iE, str6);
                                        uglVarA.g(iE, str6);
                                        b8Var2.b(new v7(iE, str6));
                                        i8++;
                                    }
                                } else {
                                    size4 = list.size();
                                    i5 = 0;
                                    while (i5 < size4) {
                                        r47 r47Var3 = (r47) list.get(i5);
                                        int iE2 = iglVar2.e(i5);
                                        String str7 = r47Var3.a;
                                        yvwVar2.c(iE2, str7);
                                        uglVarA.g(iE2, str7);
                                        b8Var2.b(new v7(iE2, str7));
                                        i5++;
                                        list = list;
                                    }
                                }
                                g41Var.s.c(i, yvwVar2);
                                yvwVar3.c(i, uglVarA);
                            }
                        }
                        accessibilityNodeInfo4.setScreenReaderFocusable(ln1.d0(civVar5, resources4));
                        iD = g41Var.C.d(i);
                        if (iD != -1) {
                            ra1VarV2 = qri.V(a41Var2.getAndroidViewsHandler$ui(), iD);
                            if (ra1VarV2 != null) {
                                accessibilityNodeInfo4.setTraversalBefore(ra1VarV2);
                                a41Var = a41Var2;
                            } else {
                                a41Var = a41Var2;
                                accessibilityNodeInfo4.setTraversalBefore(a41Var, iD);
                            }
                            bundle = null;
                            g41Var.j(i, b8Var2, g41Var.E, null);
                        } else {
                            bundle = null;
                            a41Var = a41Var2;
                        }
                        iD2 = g41Var.D.d(i);
                        if (iD2 != -1 && (ra1VarV = qri.V(a41Var.getAndroidViewsHandler$ui(), iD2)) != null) {
                            accessibilityNodeInfo4.setTraversalAfter(ra1VarV);
                            g41Var.j(i, b8Var2, g41Var.F, bundle);
                        }
                        str = (String) eo1.y(whvVar, iiv.b);
                        if (str != null) {
                            b8Var2.h(str);
                            Unit unit21 = Unit.a;
                        }
                        b8Var = b8Var2;
                    } else {
                        g41Var = g41Var2;
                    }
                    z = true;
                    accessibilityNodeInfo4.setVisibleToUser(b0f.x(civVar5) ^ z);
                    if (civVar5.n()) {
                        civVarL = civVar5.l();
                        civVarL.getClass();
                    } else {
                        civVarL = civVar5;
                    }
                    if (civVarL.m().g()) {
                        z2 = false;
                        accessibilityNodeInfo4.setVisibleToUser(false);
                    } else {
                        z2 = false;
                    }
                    if (((iri) eo1.y(whvVar, hiv.k)) != null) {
                        accessibilityNodeInfo5.setLiveRegion(1);
                        Unit unit22 = Unit.a;
                    }
                    accessibilityNodeInfo4.setClickable(z2);
                    j7Var = (j7) eo1.y(whvVar, vhv.b);
                    if (j7Var != null) {
                        boolean zF5 = Intrinsics.f(eo1.y(whvVar, hiv.J), bool2);
                        if (putVar2 == null) {
                        }
                        if (z4) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        accessibilityNodeInfo4.setClickable(z5);
                        if (ln1.N(civVar5)) {
                            b8Var2.b(new v7(16, j7Var.a));
                        }
                        Unit unit110 = Unit.a;
                    }
                    accessibilityNodeInfo4.setLongClickable(false);
                    j7Var2 = (j7) eo1.y(whvVar, vhv.c);
                    if (j7Var2 != null) {
                        accessibilityNodeInfo4.setLongClickable(true);
                        if (ln1.N(civVar5)) {
                            b8Var2.b(new v7(32, j7Var2.a));
                        }
                        Unit unit111 = Unit.a;
                    }
                    j7Var3 = (j7) eo1.y(whvVar, vhv.q);
                    if (j7Var3 != null) {
                        b8Var2.b(new v7(16384, j7Var3.a));
                        Unit unit112 = Unit.a;
                    }
                    if (ln1.N(civVar5)) {
                        j7Var9 = (j7) eo1.y(whvVar, vhv.k);
                        if (j7Var9 != null) {
                            b8Var2.b(new v7(2097152, j7Var9.a));
                            Unit unit113 = Unit.a;
                        }
                        j7Var10 = (j7) eo1.y(whvVar, vhv.p);
                        if (j7Var10 != null) {
                            b8Var2.b(new v7(android.R.id.accessibilityActionImeEnter, j7Var10.a));
                            Unit unit114 = Unit.a;
                        }
                        j7Var11 = (j7) eo1.y(whvVar, vhv.r);
                        if (j7Var11 != null) {
                            b8Var2.b(new v7(AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM, j7Var11.a));
                            Unit unit115 = Unit.a;
                        }
                        j7Var12 = (j7) eo1.y(whvVar, vhv.s);
                        if (j7Var12 != null) {
                            if (accessibilityNodeInfo5.isFocused()) {
                                primaryClipDescription = a41Var2.m6getClipboardManager().a().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    b8Var2.b(new v7(32768, j7Var12.a));
                                }
                            }
                            Unit unit116 = Unit.a;
                        }
                    }
                    strT = g41.t(civVar5);
                    if (strT != null) {
                        accessibilityNodeInfo5.setTextSelection(g41Var.r(civVar5), g41Var.q(civVar5));
                        j7Var8 = (j7) eo1.y(whvVar, vhv.j);
                        if (j7Var8 != null) {
                            str3 = j7Var8.a;
                        } else {
                            str3 = null;
                        }
                        b8Var2.b(new v7(131072, str3));
                        b8Var2.a(256);
                        b8Var2.a(512);
                        accessibilityNodeInfo4.setMovementGranularities(11);
                        list2 = (List) eo1.y(whvVar, hiv.a);
                        if (list2 != null) {
                            bvhVarW = bvhVar2.w();
                            while (true) {
                                if (bvhVarW == null) {
                                    bvhVarW = null;
                                    break;
                                }
                                whvVarY2 = bvhVarW.y();
                                if (whvVarY2 == null) {
                                }
                                bvhVarW = bvhVarW.w();
                            }
                            if (bvhVarW == null) {
                                accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                            } else {
                                whvVarY = bvhVarW.y();
                                if (whvVarY != null) {
                                    objG3 = whvVarY.b.g(livVar5);
                                    if (objG3 == null) {
                                        objG3 = null;
                                    }
                                    zF = Intrinsics.f(objG3, bool2);
                                } else {
                                    zF = false;
                                }
                                if (zF) {
                                    accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                }
                            }
                        } else {
                            bvhVarW = bvhVar2.w();
                            while (true) {
                                if (bvhVarW == null) {
                                    bvhVarW = null;
                                    break;
                                }
                                whvVarY2 = bvhVarW.y();
                                if (whvVarY2 == null) {
                                }
                                bvhVarW = bvhVarW.w();
                            }
                            if (bvhVarW == null) {
                                accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                            } else {
                                whvVarY = bvhVarW.y();
                                if (whvVarY != null) {
                                    objG3 = whvVarY.b.g(livVar5);
                                    if (objG3 == null) {
                                        objG3 = null;
                                    }
                                    zF = Intrinsics.f(objG3, bool2);
                                } else {
                                    zF = false;
                                }
                                if (zF) {
                                    accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceG = b8Var2.g();
                    if (charSequenceG != null) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (nhlVar4.c(hiv.A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (nhlVar4.c(hiv.Q)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    accessibilityNodeInfo5.setAvailableExtraData(arrayList);
                    cfrVar = (cfr) eo1.y(whvVar, hiv.c);
                    if (cfrVar != null) {
                        f = cfrVar.a;
                        pr4Var = cfrVar.b;
                        livVar2 = vhv.i;
                        if (nhlVar4.c(livVar2)) {
                            b8Var2.h("android.widget.SeekBar");
                        } else {
                            b8Var2.h("android.widget.ProgressBar");
                        }
                        if (cfrVar != cfr.d) {
                            accessibilityNodeInfo5.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) pr4Var.f()).floatValue(), ((Number) pr4Var.l()).floatValue(), f));
                        }
                        if (nhlVar4.c(livVar2)) {
                            fFloatValue = ((Number) pr4Var.l()).floatValue();
                            fFloatValue2 = ((Number) pr4Var.f()).floatValue();
                            if (fFloatValue < fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f < fFloatValue) {
                                b8Var2.b(v7.k);
                            }
                            fFloatValue3 = ((Number) pr4Var.f()).floatValue();
                            fFloatValue4 = ((Number) pr4Var.l()).floatValue();
                            if (fFloatValue3 > fFloatValue4) {
                                fFloatValue3 = fFloatValue4;
                            }
                            if (f > fFloatValue3) {
                                b8Var2.b(v7.l);
                            }
                        }
                    }
                    if (ln1.N(civVar5)) {
                        b8Var2.b(new v7(android.R.id.accessibilityActionSetProgress, j7Var7.a));
                    }
                    dz4Var = (dz4) eo1.y(civVar5.k(), hiv.f);
                    if (dz4Var != null) {
                        b8Var2.i(a8.a(dz4Var.a, dz4Var.b, 0));
                    } else {
                        arrayList2 = new ArrayList();
                        if (eo1.y(civVar5.k(), hiv.e) != null) {
                            listJ = civ.j(4, civVar5);
                            size3 = listJ.size();
                            while (i3 < size3) {
                                civVar2 = (civ) listJ.get(i3);
                                if (civVar2.k().b.c(hiv.J)) {
                                    arrayList2.add(civVar2);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            zL = bb20.l(arrayList2);
                            if (zL) {
                                size = 1;
                            } else {
                                size = arrayList2.size();
                            }
                            if (zL) {
                                size2 = arrayList2.size();
                            } else {
                                size2 = 1;
                            }
                            b8Var2.i(a8.a(size, size2, 0));
                        }
                    }
                    bb20.A0(b8Var2, civVar5);
                    byuVar = (byu) eo1.y(whvVar, hiv.v);
                    j7 j7Var14 = (j7) eo1.y(whvVar, vhv.d);
                    if (byuVar != null) {
                        objG = civVar5.k().b.g(hiv.f);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG == null) {
                            objG2 = civVar5.k().b.g(hiv.e);
                            if (objG2 == null) {
                                objG2 = null;
                            }
                            if (objG2 == null) {
                                b8Var2.h("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) byuVar.b.invoke()).floatValue() > 0.0f) {
                            b8Var2.l(true);
                        }
                        if (ln1.N(civVar5)) {
                            if (g41.z(byuVar)) {
                                b8Var2.b(v7.k);
                                bvhVar = bvhVar2;
                                if (bvhVar.A == huh.Rtl) {
                                    v7Var2 = v7.q;
                                } else {
                                    v7Var2 = v7.s;
                                }
                                b8Var2.b(v7Var2);
                            } else {
                                bvhVar = bvhVar2;
                            }
                            if (g41.y(byuVar)) {
                                b8Var2.b(v7.l);
                                if (bvhVar.A == huh.Rtl) {
                                    v7Var = v7.s;
                                } else {
                                    v7Var = v7.q;
                                }
                                b8Var2.b(v7Var);
                            }
                        }
                    }
                    byuVar2 = (byu) eo1.y(whvVar, hiv.w);
                    if (byuVar2 != null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        cn1.g(b8Var2, civVar5);
                    }
                    accessibilityNodeInfo4.setPaneTitle((CharSequence) eo1.y(whvVar, hiv.d));
                    if (ln1.N(civVar5)) {
                        j7Var4 = (j7) eo1.y(whvVar, vhv.t);
                        if (j7Var4 != null) {
                            b8Var2.b(new v7(262144, j7Var4.a));
                            Unit unit117 = Unit.a;
                        }
                        j7Var5 = (j7) eo1.y(whvVar, vhv.u);
                        if (j7Var5 != null) {
                            b8Var2.b(new v7(524288, j7Var5.a));
                            Unit unit118 = Unit.a;
                        }
                        j7Var6 = (j7) eo1.y(whvVar, vhv.v);
                        if (j7Var6 != null) {
                            b8Var2.b(new v7(ByteChannelKt.CHANNEL_MAX_SIZE, j7Var6.a));
                            Unit unit119 = Unit.a;
                        }
                        livVar = vhv.x;
                        if (whvVar.b.c(vhv.x)) {
                            list = (List) whvVar.k(livVar);
                            if (list.size() < iglVar2.b) {
                                k530.f(d6e.q(new StringBuilder("Can't have more than "), " custom actions for one widget", iglVar2.b));
                                return null;
                            }
                            i4 = 0;
                            yvwVar2 = new yvw(0);
                            uglVarA = ign.a();
                            yvwVar3 = yvwVar;
                            if (yvwVar3.b) {
                                ut3.q0(yvwVar3);
                            }
                            if (ln1.m(yvwVar3.e, i, yvwVar3.c) < 0) {
                                z3 = false;
                            }
                            if (z3) {
                                uglVar = (ugl) ut3.h0(yvwVar3, i);
                                iglVar = new igl();
                                iArr = iglVar2.a;
                                while (i4 < i6) {
                                    iglVar.b(iArr[i4]);
                                    i4++;
                                }
                                arrayList3 = new ArrayList();
                                size5 = list.size();
                                i7 = 0;
                                while (i7 < size5) {
                                    int i35 = size5;
                                    r47Var = (r47) list.get(i7);
                                    uglVar.getClass();
                                    int i36 = i7;
                                    str2 = r47Var.a;
                                    if (uglVar.d(str2) >= 0) {
                                        iD3 = uglVar.d(str2);
                                        if (iD3 >= 0) {
                                            tsi.O("There is no key " + ((Object) str2) + " in the map");
                                            throw null;
                                        }
                                        int i37 = uglVar.c[iD3];
                                        yvwVar2.c(i37, str2);
                                        uglVarA.g(i37, str2);
                                        iglVar.g(i37);
                                        b8Var2.b(new v7(i37, str2));
                                        Unit unit23 = Unit.a;
                                    } else {
                                        arrayList3.add(r47Var);
                                    }
                                    i7 = i36 + 1;
                                    size5 = i35;
                                    uglVar = uglVar;
                                }
                                i8 = 0;
                                while (i8 < size6) {
                                    r47 r47Var4 = (r47) arrayList3.get(i8);
                                    int iE3 = iglVar.e(i8);
                                    String str8 = r47Var4.a;
                                    yvwVar2.c(iE3, str8);
                                    uglVarA.g(iE3, str8);
                                    b8Var2.b(new v7(iE3, str8));
                                    i8++;
                                }
                            } else {
                                size4 = list.size();
                                i5 = 0;
                                while (i5 < size4) {
                                    r47 r47Var5 = (r47) list.get(i5);
                                    int iE4 = iglVar2.e(i5);
                                    String str9 = r47Var5.a;
                                    yvwVar2.c(iE4, str9);
                                    uglVarA.g(iE4, str9);
                                    b8Var2.b(new v7(iE4, str9));
                                    i5++;
                                    list = list;
                                }
                            }
                            g41Var.s.c(i, yvwVar2);
                            yvwVar3.c(i, uglVarA);
                        }
                    }
                    accessibilityNodeInfo4.setScreenReaderFocusable(ln1.d0(civVar5, resources4));
                    iD = g41Var.C.d(i);
                    if (iD != -1) {
                        ra1VarV2 = qri.V(a41Var2.getAndroidViewsHandler$ui(), iD);
                        if (ra1VarV2 != null) {
                            accessibilityNodeInfo4.setTraversalBefore(ra1VarV2);
                            a41Var = a41Var2;
                        } else {
                            a41Var = a41Var2;
                            accessibilityNodeInfo4.setTraversalBefore(a41Var, iD);
                        }
                        bundle = null;
                        g41Var.j(i, b8Var2, g41Var.E, null);
                    } else {
                        bundle = null;
                        a41Var = a41Var2;
                    }
                    iD2 = g41Var.D.d(i);
                    if (iD2 != -1) {
                        accessibilityNodeInfo4.setTraversalAfter(ra1VarV);
                        g41Var.j(i, b8Var2, g41Var.F, bundle);
                    }
                    str = (String) eo1.y(whvVar, iiv.b);
                    if (str != null) {
                        b8Var2.h(str);
                        Unit unit24 = Unit.a;
                    }
                    b8Var = b8Var2;
                } else {
                    g41Var = g41Var2;
                    b8Var = null;
                }
            }
        }
        if (g41Var.p) {
            if (i == g41Var.l) {
                g41Var.n = b8Var;
            }
            if (i == g41Var.m) {
                g41Var.o = b8Var;
            }
        }
        return b8Var;
    }

    @Override // defpackage.s0f
    public final b8 r(int i) {
        g41 g41Var = this.i;
        if (i != 1) {
            if (i == 2) {
                return o(g41Var.l);
            }
            k530.l(fbu.f(i, "Unknown focus type: "));
            return null;
        }
        int i2 = g41Var.m;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return o(i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:157:0x026a  */
    /* JADX WARN: Code duplicated, block: B:270:0x0441  */
    /* JADX WARN: Code duplicated, block: B:271:0x0443  */
    /* JADX WARN: Code duplicated, block: B:274:0x0448  */
    /* JADX WARN: Code duplicated, block: B:275:0x044a  */
    /* JADX WARN: Code duplicated, block: B:278:0x0450  */
    /* JADX WARN: Code duplicated, block: B:279:0x0452  */
    /* JADX WARN: Code duplicated, block: B:282:0x0458  */
    /* JADX WARN: Code duplicated, block: B:283:0x045a  */
    /* JADX WARN: Code duplicated, block: B:286:0x0460  */
    /* JADX WARN: Code duplicated, block: B:287:0x0462  */
    /* JADX WARN: Code duplicated, block: B:290:0x0468  */
    /* JADX WARN: Code duplicated, block: B:291:0x046a  */
    /* JADX WARN: Code duplicated, block: B:298:0x0476  */
    /* JADX WARN: Code duplicated, block: B:305:0x0482  */
    /* JADX WARN: Code duplicated, block: B:308:0x0487  */
    /* JADX WARN: Code duplicated, block: B:310:0x048f  */
    /* JADX WARN: Code duplicated, block: B:313:0x049a  */
    /* JADX WARN: Code duplicated, block: B:316:0x049f  */
    /* JADX WARN: Code duplicated, block: B:318:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:320:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:323:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:326:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:328:0x04de  */
    /* JADX WARN: Code duplicated, block: B:330:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:333:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:335:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:337:0x0517  */
    /* JADX WARN: Code duplicated, block: B:341:0x051e  */
    /* JADX WARN: Code duplicated, block: B:343:0x0528  */
    /* JADX WARN: Code duplicated, block: B:346:0x052d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:386:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:388:0x05af  */
    /* JADX WARN: Code duplicated, block: B:391:0x05b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:393:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:394:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:396:0x05c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:397:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:400:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:402:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:409:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:411:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:413:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:414:0x0601  */
    /* JADX WARN: Code duplicated, block: B:416:0x0605  */
    /* JADX WARN: Code duplicated, block: B:418:0x060b  */
    /* JADX WARN: Code duplicated, block: B:419:0x060d  */
    /* JADX WARN: Code duplicated, block: B:422:0x0612  */
    /* JADX WARN: Code duplicated, block: B:520:0x074b  */
    /* JADX WARN: Code duplicated, block: B:522:0x0755  */
    /* JADX WARN: Code duplicated, block: B:529:0x0767  */
    /* JADX WARN: Code duplicated, block: B:530:0x0771  */
    /* JADX WARN: Code duplicated, block: B:94:0x0148  */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x01bc, code lost:
    
        r1 = null;
     */
    @Override // defpackage.s0f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(int r24, int r25, android.os.Bundle r26) {
        /*
            Method dump skipped, instruction units count: 2212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b41.w(int, int, android.os.Bundle):boolean");
    }
}
