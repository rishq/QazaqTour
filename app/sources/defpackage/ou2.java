package defpackage;

import java.util.Objects;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ou2 {
    public static final ou2 c;
    public final String a;
    public final pb2 b;

    static {
        Logger logger = Logger.getLogger(ou2.class.getName());
        ra2 ra2Var = ra2.STRING;
        iwg iwgVarA = iwg.a(ra2Var, "service.name");
        iwg iwgVarA2 = iwg.a(ra2Var, "telemetry.sdk.language");
        iwg iwgVarA3 = iwg.a(ra2Var, "telemetry.sdk.name");
        iwg iwgVarA4 = iwg.a(ra2Var, "telemetry.sdk.version");
        ou2 ou2VarA = a(o42.e, null);
        ou2 ou2VarA2 = a(pb2.b(iwgVarA, "unknown_service:java"), null);
        lb1 lb1Var = new lb1((byte) 1);
        lb1Var.n(iwgVarA3, "opentelemetry");
        lb1Var.n(iwgVarA2, "java");
        lb1Var.n(iwgVarA4, "1.64.0");
        ou2 ou2VarA3 = a(lb1Var.j(), null);
        if (!ou2VarA3.equals(ou2VarA)) {
            lb1 lb1Var2 = new lb1((byte) 1);
            String str = ou2VarA2.a;
            pb2 pb2Var = ou2VarA2.b;
            byte b = 0;
            if (pb2Var != null) {
                pb2Var.forEach(new p42(lb1Var2, b));
            }
            String str2 = ou2VarA3.a;
            pb2 pb2Var2 = ou2VarA3.b;
            if (pb2Var2 != null) {
                pb2Var2.forEach(new p42(lb1Var2, b));
            }
            if (str2 == null) {
                ou2VarA2 = a(lb1Var2.j(), str);
            } else if (str == null) {
                ou2VarA2 = a(lb1Var2.j(), str2);
            } else if (str2.equals(str)) {
                ou2VarA2 = a(lb1Var2.j(), str);
            } else {
                logger.info("Attempting to merge Resources with different schemaUrls. The resulting Resource will have no schemaUrl assigned. Schema 1: " + str + " Schema 2: " + str2);
                ou2VarA2 = a(lb1Var2.j(), null);
            }
        }
        c = ou2VarA2;
    }

    public ou2(pb2 pb2Var, String str) {
        this.a = str;
        if (pb2Var != null) {
            this.b = pb2Var;
        } else {
            k530.j("Null attributes");
            throw null;
        }
    }

    public static ou2 a(pb2 pb2Var, String str) {
        Objects.requireNonNull(pb2Var, "attributes");
        pb2Var.forEach(new gat());
        return new ou2(pb2Var, str);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ou2) {
            ou2 ou2Var = (ou2) obj;
            String str = this.a;
            if (str != null ? str.equals(ou2Var.a) : ou2Var.a == null) {
                if (this.b.equals(ou2Var.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() ^ (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Resource{schemaUrl=" + this.a + ", attributes=" + this.b + "}";
    }
}
