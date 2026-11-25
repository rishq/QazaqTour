package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.settings.PrivacySettingsFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j9r extends k9r {
    public static final j9r a = new j9r();

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        PrivacySettingsFragment privacySettingsFragment = (PrivacySettingsFragment) fragment;
        privacySettingsFragment.getClass();
        mvv mvvVar = privacySettingsFragment.d;
        if (mvvVar == null) {
            Intrinsics.l("settingsNavigator");
            throw null;
        }
        mvvVar.e(R.string.blocked_members_page_title);
        ConnectionsListFragment connectionsListFragmentD = (ConnectionsListFragment) mvvVar.b.F("ConnectionsListFragment");
        if (connectionsListFragmentD == null) {
            ConnectionsListFragment.o.getClass();
            connectionsListFragmentD = fv5.d(d46.b);
        }
        mvvVar.d(connectionsListFragmentD, "ConnectionsListFragment");
    }
}
