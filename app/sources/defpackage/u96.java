package defpackage;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u96 {
    public static final String CONTACT_BOOK = "contact-book";
    public static final a Companion = new a(null);
    private final List<t96> contacts;
    private final k3q personal;
    private final String source;

    public u96(String str, List<t96> list, k3q k3qVar) {
        str.getClass();
        list.getClass();
        k3qVar.getClass();
        this.source = str;
        this.contacts = list;
        this.personal = k3qVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ u96 copy$default(u96 u96Var, String str, List list, k3q k3qVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = u96Var.source;
        }
        if ((i & 2) != 0) {
            list = u96Var.contacts;
        }
        if ((i & 4) != 0) {
            k3qVar = u96Var.personal;
        }
        return u96Var.copy(str, list, k3qVar);
    }

    public final String component1() {
        return this.source;
    }

    public final List<t96> component2() {
        return this.contacts;
    }

    public final k3q component3() {
        return this.personal;
    }

    public final u96 copy(String str, List<t96> list, k3q k3qVar) {
        str.getClass();
        list.getClass();
        k3qVar.getClass();
        return new u96(str, list, k3qVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u96)) {
            return false;
        }
        u96 u96Var = (u96) obj;
        return Intrinsics.f(this.source, u96Var.source) && Intrinsics.f(this.contacts, u96Var.contacts) && Intrinsics.f(this.personal, u96Var.personal);
    }

    public final List<t96> getContacts() {
        return this.contacts;
    }

    public final k3q getPersonal() {
        return this.personal;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        return this.personal.hashCode() + fbu.b(this.source.hashCode() * 31, 31, this.contacts);
    }

    public String toString() {
        return "ContactBookUploadForm(source=" + this.source + ", contacts=" + this.contacts + ", personal=" + this.personal + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }
}
