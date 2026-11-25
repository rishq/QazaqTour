package defpackage;

import io.ktor.http.LinkHeader;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class r4e implements p4e {
    public i410 b;
    public eh8 c;
    public i6l d;
    public zt8 e;
    public q4e f;
    public ew3 g;
    public List h;
    public final List i;
    public e3s j;
    public e3s k;
    public vmh l;
    public ckl m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public List s;
    public zg1 t;
    public boolean u;
    public final LinkedHashMap v;
    public Boolean w;
    public boolean x;
    public final /* synthetic */ s4e y;

    public r4e(s4e s4eVar, i410 i410Var, eh8 eh8Var, i6l i6lVar, zt8 zt8Var, ew3 ew3Var, List list, List list2, e3s e3sVar, vmh vmhVar) {
        if (i410Var == null) {
            a(0);
            throw null;
        }
        if (eh8Var == null) {
            a(1);
            throw null;
        }
        if (i6lVar == null) {
            a(2);
            throw null;
        }
        if (zt8Var == null) {
            a(3);
            throw null;
        }
        if (ew3Var == null) {
            a(4);
            throw null;
        }
        if (list == null) {
            a(5);
            throw null;
        }
        if (list2 == null) {
            a(6);
            throw null;
        }
        if (vmhVar == null) {
            a(7);
            throw null;
        }
        this.y = s4eVar;
        this.f = null;
        this.k = s4eVar.l;
        this.n = true;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = s4eVar.u;
        this.s = null;
        this.t = null;
        this.u = s4eVar.v;
        this.v = new LinkedHashMap();
        this.w = null;
        this.x = false;
        this.b = i410Var;
        this.c = eh8Var;
        this.d = i6lVar;
        this.e = zt8Var;
        this.g = ew3Var;
        this.h = list;
        this.i = list2;
        this.j = e3sVar;
        this.l = vmhVar;
        this.m = null;
    }

    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                i2 = 2;
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case 3:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 14:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case 6:
                objArr[0] = "newContextReceiverParameters";
                break;
            case 7:
                objArr[0] = "newReturnType";
                break;
            case 8:
                objArr[0] = "owner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 10:
                objArr[0] = "modality";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 17:
                objArr[0] = "name";
                break;
            case 19:
            case 21:
                objArr[0] = "parameters";
                break;
            case 23:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[0] = "contextReceiverParameters";
                break;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                objArr[0] = "additionalAnnotations";
                break;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            default:
                objArr[0] = "substitution";
                break;
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                objArr[0] = "userDataKey";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "setOwner";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 11:
                objArr[1] = "setModality";
                break;
            case 13:
                objArr[1] = "setVisibility";
                break;
            case 15:
                objArr[1] = "setKind";
                break;
            case 16:
                objArr[1] = "setCopyOverrides";
                break;
            case 18:
                objArr[1] = "setName";
                break;
            case 20:
                objArr[1] = "setValueParameters";
                break;
            case 22:
                objArr[1] = "setTypeParameters";
                break;
            case 24:
                objArr[1] = "setReturnType";
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                objArr[1] = "setContextReceiverParameters";
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                objArr[1] = "setOriginal";
                break;
            case 30:
                objArr[1] = "setSignatureChange";
                break;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                objArr[1] = "setPreserveSourceElement";
                break;
            case 32:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                objArr[1] = "setAdditionalAnnotations";
                break;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                objArr[1] = "setSubstitution";
                break;
            case 40:
                objArr[1] = "putUserData";
                break;
            case 41:
                objArr[1] = "getSubstitution";
                break;
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                objArr[1] = "setJustForTypeSubstitution";
                break;
        }
        switch (i) {
            case 8:
                objArr[2] = "setOwner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                break;
            case 10:
                objArr[2] = "setModality";
                break;
            case 12:
                objArr[2] = "setVisibility";
                break;
            case 14:
                objArr[2] = "setKind";
                break;
            case 17:
                objArr[2] = "setName";
                break;
            case 19:
                objArr[2] = "setValueParameters";
                break;
            case 21:
                objArr[2] = "setTypeParameters";
                break;
            case 23:
                objArr[2] = "setReturnType";
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[2] = "setContextReceiverParameters";
                break;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                objArr[2] = "setAdditionalAnnotations";
                break;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                objArr[2] = "setSubstitution";
                break;
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                objArr[2] = "putUserData";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                throw new IllegalStateException(str2);
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static /* synthetic */ zg1 b(r4e r4eVar) {
        return r4eVar.t;
    }

    public static /* synthetic */ List c(r4e r4eVar) {
        return r4eVar.s;
    }

    public static /* synthetic */ boolean d(r4e r4eVar) {
        return r4eVar.r;
    }

    public static /* synthetic */ boolean e(r4e r4eVar) {
        return r4eVar.u;
    }

    public static /* synthetic */ Boolean f(r4e r4eVar) {
        return r4eVar.w;
    }

    public static /* synthetic */ LinkedHashMap g(r4e r4eVar) {
        return r4eVar.v;
    }

    @Override // defpackage.p4e
    public final p4e A(i6l i6lVar) {
        if (i6lVar != null) {
            this.d = i6lVar;
            return this;
        }
        a(10);
        throw null;
    }

    @Override // defpackage.p4e
    public final p4e D() {
        this.r = true;
        return this;
    }

    @Override // defpackage.p4e
    public final p4e E(eh8 eh8Var) {
        this.c = eh8Var;
        return this;
    }

    @Override // defpackage.p4e
    public final p4e I(ckl cklVar) {
        this.m = cklVar;
        return this;
    }

    @Override // defpackage.p4e
    public final p4e J(ew3 ew3Var) {
        if (ew3Var != null) {
            this.g = ew3Var;
            return this;
        }
        a(14);
        throw null;
    }

    @Override // defpackage.p4e
    public final p4e M() {
        this.p = true;
        return this;
    }

    @Override // defpackage.p4e
    public final p4e P() {
        this.v.put(n6h.I, Boolean.TRUE);
        return this;
    }

    @Override // defpackage.p4e
    public final p4e R(y9a y9aVar) {
        if (y9aVar != null) {
            this.s = y9aVar;
            return this;
        }
        a(21);
        throw null;
    }

    @Override // defpackage.p4e
    public final p4e U(vmh vmhVar) {
        if (vmhVar != null) {
            this.l = vmhVar;
            return this;
        }
        a(23);
        throw null;
    }

    @Override // defpackage.p4e
    public final p4e V() {
        this.o = true;
        return this;
    }

    @Override // defpackage.p4e
    public final q4e build() {
        return this.y.t0(this);
    }

    public final void h() {
        this.x = true;
    }

    public final void i(q4e q4eVar) {
        this.f = q4eVar;
    }

    @Override // defpackage.p4e
    public final p4e j(List list) {
        if (list != null) {
            this.h = list;
            return this;
        }
        a(19);
        throw null;
    }

    public final void k() {
        this.p = true;
    }

    @Override // defpackage.p4e
    public final p4e l(zt8 zt8Var) {
        if (zt8Var != null) {
            this.e = zt8Var;
            return this;
        }
        a(12);
        throw null;
    }

    public final p4e m(i410 i410Var) {
        if (i410Var != null) {
            this.b = i410Var;
            return this;
        }
        a(37);
        throw null;
    }

    @Override // defpackage.p4e
    public final p4e q(e3s e3sVar) {
        this.k = e3sVar;
        return this;
    }

    @Override // defpackage.p4e
    public final p4e v() {
        this.u = true;
        return this;
    }

    @Override // defpackage.p4e
    public final p4e w(zg1 zg1Var) {
        if (zg1Var != null) {
            this.t = zg1Var;
            return this;
        }
        a(35);
        throw null;
    }

    @Override // defpackage.p4e
    public final p4e y() {
        this.n = false;
        return this;
    }
}
