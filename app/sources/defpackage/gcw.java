package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class gcw extends s4e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gcw(eh8 eh8Var, gcw gcwVar, zg1 zg1Var, ckl cklVar, ew3 ew3Var, ysw yswVar) {
        super(zg1Var, ew3Var, eh8Var, gcwVar, cklVar, yswVar);
        if (eh8Var == null) {
            g0(0);
            throw null;
        }
        if (zg1Var == null) {
            g0(1);
            throw null;
        }
        if (cklVar == null) {
            g0(2);
            throw null;
        }
        if (ew3Var == null) {
            g0(3);
            throw null;
        }
        if (yswVar != null) {
        } else {
            g0(4);
            throw null;
        }
    }

    public static gcw B0(eh8 eh8Var, ckl cklVar, ew3 ew3Var, ysw yswVar) {
        yg1 yg1Var = ofj.d;
        if (cklVar == null) {
            g0(7);
            throw null;
        }
        if (ew3Var == null) {
            g0(8);
            throw null;
        }
        if (yswVar != null) {
            return new gcw(eh8Var, null, yg1Var, cklVar, ew3Var, yswVar);
        }
        g0(9);
        throw null;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? 2 : 3];
        switch (i) {
            case 1:
            case 6:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 13 || i == 18 || i == 23) {
            objArr[1] = "initialize";
        } else if (i == 24) {
            objArr[1] = "getOriginal";
        } else if (i == 29) {
            objArr[1] = "copy";
        } else if (i != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 23 && i != 24 && i != 29 && i != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.fw3
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public gcw n(eh8 eh8Var, i6l i6lVar, zt8 zt8Var, ew3 ew3Var) {
        return (gcw) r0(eh8Var, i6lVar, zt8Var, ew3Var);
    }

    @Override // defpackage.hh8
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final gcw q0() {
        gcw gcwVar = (gcw) super.q0();
        if (gcwVar != null) {
            return gcwVar;
        }
        g0(24);
        throw null;
    }

    @Override // defpackage.s4e
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public final gcw v0(e3s e3sVar, e3s e3sVar2, List list, List list2, List list3, vmh vmhVar, i6l i6lVar, zt8 zt8Var) {
        if (list == null) {
            g0(14);
            throw null;
        }
        if (list2 == null) {
            g0(15);
            throw null;
        }
        if (list3 == null) {
            g0(16);
            throw null;
        }
        if (zt8Var != null) {
            return E0(e3sVar, e3sVar2, list, list2, list3, vmhVar, i6lVar, zt8Var, null);
        }
        g0(17);
        throw null;
    }

    public gcw E0(e3s e3sVar, e3s e3sVar2, List list, List list2, List list3, vmh vmhVar, i6l i6lVar, zt8 zt8Var, Map map) {
        if (list == null) {
            g0(19);
            throw null;
        }
        if (list2 == null) {
            g0(20);
            throw null;
        }
        if (list3 == null) {
            g0(21);
            throw null;
        }
        if (zt8Var == null) {
            g0(22);
            throw null;
        }
        super.v0(e3sVar, e3sVar2, list, list2, list3, vmhVar, i6lVar, zt8Var);
        if (map != null && !map.isEmpty()) {
            this.E = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // defpackage.s4e, defpackage.q4e
    public p4e b0() {
        return w0(m410.b);
    }

    @Override // defpackage.s4e
    public s4e s0(zg1 zg1Var, ew3 ew3Var, eh8 eh8Var, q4e q4eVar, ckl cklVar, ysw yswVar) {
        if (eh8Var == null) {
            g0(25);
            throw null;
        }
        if (ew3Var == null) {
            g0(26);
            throw null;
        }
        if (zg1Var == null) {
            g0(27);
            throw null;
        }
        gcw gcwVar = (gcw) q4eVar;
        if (cklVar == null) {
            cklVar = getName();
        }
        return new gcw(eh8Var, gcwVar, zg1Var, cklVar, ew3Var, yswVar);
    }
}
