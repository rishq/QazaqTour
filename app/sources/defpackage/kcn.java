package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kcn {
    public static final a Companion = new a(null);
    private static final kcn DEFAULT = new kcn(0, 0);
    private final int unread;
    private final int unseen;

    public kcn(int i, int i2) {
        this.unseen = i;
        this.unread = i2;
    }

    public static /* synthetic */ kcn copy$default(kcn kcnVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = kcnVar.unseen;
        }
        if ((i3 & 2) != 0) {
            i2 = kcnVar.unread;
        }
        return kcnVar.copy(i, i2);
    }

    public final int component1() {
        return this.unseen;
    }

    public final int component2() {
        return this.unread;
    }

    public final kcn copy(int i, int i2) {
        return new kcn(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kcn)) {
            return false;
        }
        kcn kcnVar = (kcn) obj;
        return this.unseen == kcnVar.unseen && this.unread == kcnVar.unread;
    }

    public final int getUnread() {
        return this.unread;
    }

    public final int getUnseen() {
        return this.unseen;
    }

    public int hashCode() {
        return Integer.hashCode(this.unread) + (Integer.hashCode(this.unseen) * 31);
    }

    public String toString() {
        return fbu.e(this.unseen, this.unread, "NotificationStatusApiModel(unseen=", ", unread=", ")");
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final kcn getDEFAULT() {
            return kcn.DEFAULT;
        }

        private a() {
        }
    }
}
