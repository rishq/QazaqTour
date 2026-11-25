package defpackage;

import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ev4 implements lv4 {
    public final CollaboratorActionModalDialogConfig a;

    public ev4(CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig) {
        this.a = collaboratorActionModalDialogConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ev4) && this.a.equals(((ev4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowCollaboratorActionModal(config=" + this.a + ")";
    }
}
