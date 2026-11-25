package defpackage;

import android.util.Rational;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ne6 implements Comparator {
    public final /* synthetic */ byte b;
    public final Object c;

    public ne6(lsw lswVar, b020 b020Var) {
        this.b = (byte) 28;
        this.c = lswVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long remoteId;
        Class<?> cls;
        String strB;
        String strB2;
        byte b = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                rg6 rg6Var = (rg6) obj2;
                Set set = (Set) obj3;
                rg6Var.getClass();
                long remoteId2 = 0;
                if (rg6Var instanceof ng6) {
                    remoteId = ((ng6) rg6Var).d.f.d;
                } else {
                    remoteId = rg6Var instanceof mg6 ? ((mg6) rg6Var).d.getRemoteId() : 0L;
                }
                Boolean boolValueOf = Boolean.valueOf(set.contains(Long.valueOf(remoteId)));
                rg6 rg6Var2 = (rg6) obj;
                rg6Var2.getClass();
                if (rg6Var2 instanceof ng6) {
                    remoteId2 = ((ng6) rg6Var2).d.f.d;
                } else if (rg6Var2 instanceof mg6) {
                    remoteId2 = ((mg6) rg6Var2).d.getRemoteId();
                }
                return boolValueOf.compareTo(Boolean.valueOf(set.contains(Long.valueOf(remoteId2))));
            case 1:
                int iCompare = ((ne6) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : ed5.b(((rg6) obj2).a(), ((rg6) obj).a());
            case 2:
                kiu kiuVar = (kiu) obj3;
                return ((Comparable) kiuVar.invoke(obj)).compareTo((Comparable) kiuVar.invoke(obj2));
            case 3:
                String str = (String) obj3;
                peh pehVarO = ((fgh) obj).o();
                if (pehVarO == null) {
                    p7t.j(str, "Upper bounds are always denotable. Upper bounds appear non-denotable for member: '");
                    return 0;
                }
                if (!(pehVarO instanceof ceh)) {
                    if (pehVarO instanceof igh) {
                        strB = ((igh) pehVarO).b();
                    } else {
                        cls = pehVarO.getClass();
                    }
                    bwm.v(tos.a.b(cls), "Unknown upper bound classifier: ");
                    return 0;
                }
                strB = vbh.E((ceh) pehVarO).getName();
                peh pehVarO2 = ((fgh) obj2).o();
                if (pehVarO2 == null) {
                    p7t.j(str, "Upper bounds are always denotable. Upper bounds appear non-denotable for member: '");
                    return 0;
                }
                if (pehVarO2 instanceof ceh) {
                    strB2 = vbh.E((ceh) pehVarO2).getName();
                } else {
                    if (!(pehVarO2 instanceof igh)) {
                        cls = pehVarO2.getClass();
                        bwm.v(tos.a.b(cls), "Unknown upper bound classifier: ");
                        return 0;
                    }
                    strB2 = ((igh) pehVarO2).b();
                }
                return ed5.b(strB, strB2);
            case 4:
                int iCompare2 = ((ms7) obj3).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : Long.valueOf(((ebx) obj).a).compareTo(Long.valueOf(((ebx) obj2).a));
            case 5:
                int iCompare3 = ((ms7) obj3).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : Double.valueOf(((tzc) obj2).c).compareTo(Double.valueOf(((tzc) obj).c));
            case 6:
                int iCompare4 = ((ms7) obj3).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                ff00 ff00VarI = ((gf00) obj2).i();
                ff00 ff00Var = ff00.Saved;
                return Boolean.valueOf(ff00VarI == ff00Var).compareTo(Boolean.valueOf(((gf00) obj).i() == ff00Var));
            case 7:
                int iCompare5 = ((ne6) obj3).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : Double.valueOf(((gf00) obj2).h()).compareTo(Double.valueOf(((gf00) obj).h()));
            case 8:
                List list = (List) obj3;
                return Integer.valueOf(list.indexOf(Long.valueOf(((b40) obj).getLocalId()))).compareTo(Integer.valueOf(list.indexOf(Long.valueOf(((b40) obj2).getLocalId()))));
            case 9:
                vmh vmhVar = (vmh) obj;
                Function1 function1 = (Function1) obj3;
                vmhVar.getClass();
                String string = function1.invoke(vmhVar).toString();
                vmh vmhVar2 = (vmh) obj2;
                vmhVar2.getClass();
                return ed5.b(string, function1.invoke(vmhVar2).toString());
            case 10:
                int iCompare6 = ((lff) obj3).compare(obj, obj2);
                if (iCompare6 != 0) {
                    return iCompare6;
                }
                String name = ((j020) obj).getName();
                Locale locale = Locale.ROOT;
                String lowerCase = name.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((j020) obj2).getName().toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 11:
                int iCompare7 = ((lff) obj3).compare(obj, obj2);
                return iCompare7 != 0 ? iCompare7 : new wu9(((j020) obj2).d()).compareTo(new wu9(((j020) obj).d()));
            case 12:
                int iCompare8 = ((lff) obj3).compare(obj, obj2);
                return iCompare8 != 0 ? iCompare8 : new wu9(((j020) obj2).d()).compareTo(new wu9(((j020) obj).d()));
            case 13:
                int iCompare9 = ((lff) obj3).compare(obj, obj2);
                return iCompare9 != 0 ? iCompare9 : ed5.b(((o2l) obj).a, ((o2l) obj2).a);
            case 14:
                int iCompare10 = ((lff) obj3).compare(obj, obj2);
                return iCompare10 != 0 ? iCompare10 : ed5.b(((app) obj).a, ((app) obj2).a);
            case 15:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj3;
                int iCompareTo = Boolean.valueOf(materialButton.o).compareTo(Boolean.valueOf(materialButton2.o));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            case 16:
                y20 y20Var = (y20) obj3;
                return Integer.valueOf(!Intrinsics.f((y20) obj, y20Var) ? 1 : 0).compareTo(Integer.valueOf(!Intrinsics.f((y20) obj2, y20Var) ? 1 : 0));
            case 17:
                tgl tglVar = (tgl) obj3;
                return Float.valueOf(tglVar.c(((Map.Entry) obj2).getKey())).compareTo(Float.valueOf(tglVar.c(((Map.Entry) obj).getKey())));
            case 18:
                int iCompare11 = ((cw1) obj3).compare(obj, obj2);
                return iCompare11 != 0 ? iCompare11 : Double.valueOf(((oum) obj).c).compareTo(Double.valueOf(((oum) obj2).c));
            case 19:
                int iCompare12 = ((y0o) obj3).compare(obj, obj2);
                return iCompare12 != 0 ? iCompare12 : Long.valueOf(((pik) obj2).d).compareTo(Long.valueOf(((pik) obj).d));
            case 20:
                Rational rational = (Rational) obj2;
                Rational rational2 = (Rational) obj3;
                float fFloatValue = ((Rational) obj).floatValue();
                float fFloatValue2 = rational2.floatValue();
                float f = fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
                float fFloatValue3 = rational.floatValue();
                float fFloatValue4 = rational2.floatValue();
                return Float.compare(fFloatValue3 > fFloatValue4 ? fFloatValue4 / fFloatValue3 : fFloatValue3 / fFloatValue4, f);
            case 21:
                int iCompare13 = ((y0o) obj3).compare(obj, obj2);
                return iCompare13 != 0 ? iCompare13 : Long.valueOf(wu9.f(((h020) obj2).l)).compareTo(Long.valueOf(wu9.f(((h020) obj).l)));
            case 22:
                ogl oglVar = (ogl) obj3;
                return Integer.valueOf(oglVar.c(((Number) obj).longValue())).compareTo(Integer.valueOf(oglVar.c(((Number) obj2).longValue())));
            case 23:
                int iCompare14 = ((Comparator) obj3).compare(obj, obj2);
                if (iCompare14 != 0) {
                    return iCompare14;
                }
                return bvh.U.compare(((civ) obj).c, ((civ) obj2).c);
            case 24:
                int iCompare15 = ((ne6) obj3).compare(obj, obj2);
                return iCompare15 != 0 ? iCompare15 : Integer.valueOf(((civ) obj).f).compareTo(Integer.valueOf(((civ) obj2).f));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                int iCompare16 = ((lsw) obj3).compare(obj, obj2);
                return iCompare16 != 0 ? iCompare16 : Long.valueOf(((ebx) obj).a).compareTo(Long.valueOf(((ebx) obj2).a));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                int iCompare17 = ((ne6) obj3).compare(obj, obj2);
                return iCompare17 != 0 ? iCompare17 : ed5.b(((ebx) obj).b, ((ebx) obj2).b);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                int iCompare18 = ((ne6) obj3).compare(obj, obj2);
                return iCompare18 != 0 ? iCompare18 : Boolean.valueOf(((ebx) obj).e).compareTo(Boolean.valueOf(((ebx) obj2).e));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                int iCompare19 = ((lsw) obj3).compare(obj, obj2);
                return iCompare19 != 0 ? iCompare19 : new wu9(b020.H6((c220) obj2)).compareTo(new wu9(b020.H6((c220) obj)));
            default:
                int iCompare20 = ((lsw) obj3).compare(obj, obj2);
                return iCompare20 != 0 ? iCompare20 : Long.valueOf(((eu20) obj).i).compareTo(Long.valueOf(((eu20) obj2).i));
        }
    }

    public /* synthetic */ ne6(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public ne6(Comparator comparator) {
        this.b = (byte) 23;
        this.c = comparator;
    }
}
