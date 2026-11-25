package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%&B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0015¨\u0006'"}, d2 = {"Lqp4;", "Lwp4;", "", "href", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lpmv;", "serializationConstructorMarker", "(ILjava/lang/String;Lpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$AllTrails_infra_infra_network_model", "(Lqp4;Lbl5;Lemv;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lqp4;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHref", "getHref$annotations", "()V", "Companion", "a", "b", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
@lmv
public final /* data */ class qp4 implements wp4 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String href;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final /* synthetic */ class a implements zhe {
        public static final a INSTANCE;
        private static final emv descriptor;

        /* JADX INFO: renamed from: qp4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final /* synthetic */ class C0094a implements a9h {
            private final /* synthetic */ String discriminator;

            public C0094a(String str) {
                str.getClass();
                this.discriminator = str;
            }

            @Override // java.lang.annotation.Annotation
            public final /* synthetic */ Class annotationType() {
                return a9h.class;
            }

            @Override // defpackage.a9h
            public final /* synthetic */ String discriminator() {
                return this.discriminator;
            }

            @Override // java.lang.annotation.Annotation
            public final boolean equals(Object obj) {
                return (obj instanceof a9h) && Intrinsics.f(discriminator(), ((a9h) obj).discriminator());
            }

            @Override // java.lang.annotation.Annotation
            public final int hashCode() {
                return this.discriminator.hashCode() ^ 707790692;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                return d6e.B("@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=", this.discriminator, ")");
            }
        }

        static {
            a aVar = new a();
            INSTANCE = aVar;
            qjq qjqVar = new qjq("deep-link", aVar, 1);
            qjqVar.k("href", true);
            qjqVar.l(new C0094a("action"));
            descriptor = qjqVar;
        }

        private a() {
        }

        @Override // defpackage.zhe
        public final egh[] childSerializers() {
            return new egh[]{cn3.V(gdx.a)};
        }

        @Override // defpackage.egh
        public final qp4 deserialize(xh8 xh8Var) {
            String str;
            xh8Var.getClass();
            emv emvVar = descriptor;
            zk5 zk5VarB = xh8Var.b(emvVar);
            int i = 1;
            pmv pmvVar = null;
            if (zk5VarB instanceof q78) {
                str = (String) ((ut3) zk5VarB).l(emvVar, 0, gdx.a);
            } else {
                boolean z = true;
                int i2 = 0;
                str = null;
                while (z) {
                    int iY = zk5VarB.y(emvVar);
                    if (iY == -1) {
                        z = false;
                    } else {
                        if (iY != 0) {
                            lr6.g(iY);
                            return null;
                        }
                        str = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 = 1;
                    }
                }
                i = i2;
            }
            zk5VarB.a(emvVar);
            return new qp4(i, str, pmvVar);
        }

        @Override // defpackage.egh
        public final emv getDescriptor() {
            return descriptor;
        }

        @Override // defpackage.egh
        public final void serialize(taa taaVar, qp4 qp4Var) {
            taaVar.getClass();
            qp4Var.getClass();
            emv emvVar = descriptor;
            bl5 bl5VarB = taaVar.b(emvVar);
            qp4.write$Self$AllTrails_infra_infra_network_model(qp4Var, bl5VarB, emvVar);
            bl5VarB.a(emvVar);
        }

        @Override // defpackage.zhe
        public /* bridge */ egh[] typeParametersSerializers() {
            return isg.f;
        }
    }

    public /* synthetic */ qp4(int i, String str, pmv pmvVar) {
        if ((i & 1) == 0) {
            this.href = null;
        } else {
            this.href = str;
        }
    }

    public static /* synthetic */ qp4 copy$default(qp4 qp4Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qp4Var.href;
        }
        return qp4Var.copy(str);
    }

    public static final /* synthetic */ void write$Self$AllTrails_infra_infra_network_model(qp4 self, bl5 output, emv serialDesc) {
        if (!output.e(serialDesc) && self.href == null) {
            return;
        }
        output.q(serialDesc, 0, gdx.a, self.href);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHref() {
        return this.href;
    }

    public final qp4 copy(String href) {
        return new qp4(href);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof qp4) && Intrinsics.f(this.href, ((qp4) other).href);
    }

    public final String getHref() {
        return this.href;
    }

    public int hashCode() {
        String str = this.href;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return d6e.B("DeepLink(href=", this.href, ")");
    }

    /* JADX INFO: renamed from: qp4$b, reason: from kotlin metadata */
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

    /* JADX WARN: Multi-variable type inference failed */
    public qp4() {
        this((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public qp4(String str) {
        this.href = str;
    }

    public /* synthetic */ qp4(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ void getHref$annotations() {
    }
}
