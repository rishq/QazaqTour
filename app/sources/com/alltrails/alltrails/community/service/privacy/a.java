package com.alltrails.alltrails.community.service.privacy;

import defpackage.jwo;
import defpackage.k530;
import defpackage.rr4;
import defpackage.u7r;
import defpackage.w52;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Serializable {
    private static final long serialVersionUID = 1;
    public static final b Companion = new b(null);
    private static final c PUBLIC = new c(u7r.PUBLIC);
    private static final c FOLLOWERS_ONLY = new c(u7r.FOLLOWERS_ONLY);
    private static final c ONLY_ME = new c(u7r.ONLY_ME);
    private static final C0032a ON = new C0032a(true);
    private static final C0032a OFF = new C0032a(false);

    /* JADX INFO: renamed from: com.alltrails.alltrails.community.service.privacy.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class C0032a extends a {
        private final boolean value;

        public C0032a(boolean z) {
            super(null);
            this.value = z;
        }

        public static /* synthetic */ C0032a copy$default(C0032a c0032a, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = c0032a.value;
            }
            return c0032a.copy(z);
        }

        public final boolean component1() {
            return this.value;
        }

        public final C0032a copy(boolean z) {
            return new C0032a(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0032a) && this.value == ((C0032a) obj).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return rr4.n("BooleanValue(value=", ")", this.value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class c extends a {
        private final u7r level;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(u7r u7rVar) {
            super(null);
            u7rVar.getClass();
            this.level = u7rVar;
        }

        public static /* synthetic */ c copy$default(c cVar, u7r u7rVar, int i, Object obj) {
            if ((i & 1) != 0) {
                u7rVar = cVar.level;
            }
            return cVar.copy(u7rVar);
        }

        public final u7r component1() {
            return this.level;
        }

        public final c copy(u7r u7rVar) {
            u7rVar.getClass();
            return new c(u7rVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.level == ((c) obj).level;
        }

        public final u7r getLevel() {
            return this.level;
        }

        public int hashCode() {
            return this.level.hashCode();
        }

        public String toString() {
            return "Tiered(level=" + this.level + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class d extends a {
        public static final d INSTANCE = new d();

        private d() {
            super(null);
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final int getLevelId() {
        int iZ = jwo.z(this);
        if (iZ == 0) {
            return w52.D(u7r.values(), ((c) this).getLevel());
        }
        if (iZ == 1) {
            boolean value = ((C0032a) this).getValue();
            return (value ? 1 : 0) + u7r.values().length;
        }
        if (iZ == 2) {
            return -1;
        }
        k530.a();
        return 0;
    }

    public final boolean isShareable() {
        int iZ = jwo.z(this);
        if (iZ == 0) {
            return ((c) this).getLevel() != u7r.ONLY_ME;
        }
        if (iZ == 1 || iZ == 2) {
            return false;
        }
        k530.a();
        return false;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a from(u7r u7rVar) {
            u7rVar.getClass();
            int i = com.alltrails.alltrails.community.service.privacy.b.$EnumSwitchMapping$0[u7rVar.ordinal()];
            if (i == 1) {
                return getPUBLIC();
            }
            if (i == 2) {
                return getFOLLOWERS_ONLY();
            }
            if (i == 3) {
                return getONLY_ME();
            }
            k530.a();
            return null;
        }

        public final c getFOLLOWERS_ONLY() {
            return a.FOLLOWERS_ONLY;
        }

        public final C0032a getOFF() {
            return a.OFF;
        }

        public final C0032a getON() {
            return a.ON;
        }

        public final c getONLY_ME() {
            return a.ONLY_ME;
        }

        public final c getPUBLIC() {
            return a.PUBLIC;
        }

        private b() {
        }

        public final a from(boolean z) {
            if (z) {
                return getON();
            }
            if (!z) {
                return getOFF();
            }
            k530.a();
            return null;
        }
    }

    private a() {
    }
}
