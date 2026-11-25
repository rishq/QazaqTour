package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)*B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J(\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u0012\u0004\b'\u0010%\u001a\u0004\b&\u0010\u0016¨\u0006+"}, d2 = {"Lvp4;", "Lwp4;", "", "subscriptionTier", "upsellTrigger", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lpmv;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$QazaqTour_infra_infra_network_model", "(Lvp4;Lbl5;Lemv;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lvp4;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSubscriptionTier", "getSubscriptionTier$annotations", "()V", "getUpsellTrigger", "getUpsellTrigger$annotations", "Companion", "a", "b", "QazaqTour.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
@lmv
public final /* data */ class vp4 implements wp4 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String subscriptionTier;
    private final String upsellTrigger;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final /* synthetic */ class a implements zhe {
        public static final a INSTANCE;
        private static final emv descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            qjq qjqVar = new qjq("show-mini-upsell", aVar, 2);
            qjqVar.k("subscriptionTier", true);
            qjqVar.k("upsellTrigger", true);
            qjqVar.l(new qp4.a.C0094a("action"));
            descriptor = qjqVar;
        }

        private a() {
        }

        @Override // defpackage.zhe
        public final egh[] childSerializers() {
            gdx gdxVar = gdx.a;
            return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar)};
        }

        @Override // defpackage.egh
        public final vp4 deserialize(xh8 xh8Var) {
            String str;
            int i;
            String str2;
            xh8Var.getClass();
            emv emvVar = descriptor;
            zk5 zk5VarB = xh8Var.b(emvVar);
            pmv pmvVar = null;
            if (zk5VarB instanceof q78) {
                gdx gdxVar = gdx.a;
                ut3 ut3Var = (ut3) zk5VarB;
                str2 = (String) ut3Var.l(emvVar, 0, gdxVar);
                str = (String) ut3Var.l(emvVar, 1, gdxVar);
                i = 3;
            } else {
                boolean z = true;
                int i2 = 0;
                str = null;
                String str3 = null;
                while (z) {
                    int iY = zk5VarB.y(emvVar);
                    if (iY == -1) {
                        z = false;
                    } else if (iY == 0) {
                        str3 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                    } else {
                        if (iY != 1) {
                            lr6.g(iY);
                            return null;
                        }
                        str = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                    }
                }
                i = i2;
                str2 = str3;
            }
            zk5VarB.a(emvVar);
            return new vp4(i, str2, str, pmvVar);
        }

        @Override // defpackage.egh
        public final emv getDescriptor() {
            return descriptor;
        }

        @Override // defpackage.egh
        public final void serialize(taa taaVar, vp4 vp4Var) {
            taaVar.getClass();
            vp4Var.getClass();
            emv emvVar = descriptor;
            bl5 bl5VarB = taaVar.b(emvVar);
            vp4.write$Self$QazaqTour_infra_infra_network_model(vp4Var, bl5VarB, emvVar);
            bl5VarB.a(emvVar);
        }

        @Override // defpackage.zhe
        public /* bridge */ egh[] typeParametersSerializers() {
            return isg.f;
        }
    }

    public /* synthetic */ vp4(int i, String str, String str2, pmv pmvVar) {
        if ((i & 1) == 0) {
            this.subscriptionTier = null;
        } else {
            this.subscriptionTier = str;
        }
        if ((i & 2) == 0) {
            this.upsellTrigger = null;
        } else {
            this.upsellTrigger = str2;
        }
    }

    public static /* synthetic */ vp4 copy$default(vp4 vp4Var, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vp4Var.subscriptionTier;
        }
        if ((i & 2) != 0) {
            str2 = vp4Var.upsellTrigger;
        }
        return vp4Var.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$QazaqTour_infra_infra_network_model(vp4 self, bl5 output, emv serialDesc) {
        if (output.e(serialDesc) || self.subscriptionTier != null) {
            output.q(serialDesc, 0, gdx.a, self.subscriptionTier);
        }
        if (!output.e(serialDesc) && self.upsellTrigger == null) {
            return;
        }
        output.q(serialDesc, 1, gdx.a, self.upsellTrigger);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubscriptionTier() {
        return this.subscriptionTier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUpsellTrigger() {
        return this.upsellTrigger;
    }

    public final vp4 copy(String subscriptionTier, String upsellTrigger) {
        return new vp4(subscriptionTier, upsellTrigger);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof vp4)) {
            return false;
        }
        vp4 vp4Var = (vp4) other;
        return Intrinsics.f(this.subscriptionTier, vp4Var.subscriptionTier) && Intrinsics.f(this.upsellTrigger, vp4Var.upsellTrigger);
    }

    public final String getSubscriptionTier() {
        return this.subscriptionTier;
    }

    public final String getUpsellTrigger() {
        return this.upsellTrigger;
    }

    public int hashCode() {
        String str = this.subscriptionTier;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.upsellTrigger;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return u.k("ShowMiniUpsell(subscriptionTier=", this.subscriptionTier, ", upsellTrigger=", this.upsellTrigger, ")");
    }

    /* JADX INFO: renamed from: vp4$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final egh serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public static /* synthetic */ void getSubscriptionTier$annotations() {
    }

    public static /* synthetic */ void getUpsellTrigger$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vp4() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public vp4(String str, String str2) {
        this.subscriptionTier = str;
        this.upsellTrigger = str2;
    }

    public /* synthetic */ vp4(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
