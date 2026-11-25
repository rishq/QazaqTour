package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaAlltrails;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaMostpaths;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Invalid;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Other;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Production;
import com.alltrails.greylock.infra.environment.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ri1 {
    public static volatile String d;
    public static String e;
    public static final e6x f;
    public static final g1s g;
    public static final qi1 h;
    public static final /* synthetic */ dgh[] b = {new khl(ri1.class, "currentEnvironment", "getCurrentEnvironment()Lcom/alltrails/greylock/infra/environment/NetworkEnvironment;", 0)};
    public static final ri1 a = new ri1();
    public static List c = y9a.b;

    static {
        NetworkEnvironment$Production networkEnvironment$Production = NetworkEnvironment$Production.INSTANCE;
        e6x e6xVarO = al6.O(networkEnvironment$Production);
        f = e6xVarO;
        g = oo3.s(e6xVarO);
        h = new qi1(networkEnvironment$Production);
    }

    public static String a(Context context) {
        context.getClass();
        String string = e;
        if (string == null) {
            string = context.getString(R.string.api_url);
            e = string;
            string.getClass();
        }
        String string2 = d;
        if (string2 == null) {
            string2 = context.getString(R.string.api_production_baseurl);
            string2.getClass();
        }
        return c.q(string, "{host}", string2, false);
    }

    public static String b() {
        return d;
    }

    public static List d() {
        return c;
    }

    public final a c() {
        return (a) h.getValue(this, b[0]);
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
    public final void e(String str) {
        d = str;
        a.Companion.getClass();
        a networkEnvironment$Other = NetworkEnvironment$Production.INSTANCE;
        if (!Intrinsics.f(str, networkEnvironment$Other.getApiHost())) {
            networkEnvironment$Other = NetworkEnvironment$AlphaAlltrails.INSTANCE;
            if (!Intrinsics.f(str, networkEnvironment$Other.getApiHost())) {
                networkEnvironment$Other = NetworkEnvironment$AlphaMostpaths.INSTANCE;
                if (!Intrinsics.f(str, networkEnvironment$Other.getApiHost())) {
                    if (str == null) {
                        networkEnvironment$Other = NetworkEnvironment$Invalid.INSTANCE;
                    } else {
                        networkEnvironment$Other = new NetworkEnvironment$Other(str, null, null, null, null, 30, null);
                    }
                }
            }
        }
        h.setValue(this, b[0], networkEnvironment$Other);
    }
}
