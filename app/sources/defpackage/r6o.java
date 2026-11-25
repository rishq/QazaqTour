package defpackage;

import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.cmty.collab.lists.ui.decisiondrawer.CollabListDecisionDrawerFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r6o implements hd6 {
    public final boolean a;

    public r6o(boolean z) {
        this.a = z;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        q qVarRequireActivity = contentListFragment.requireActivity();
        qVarRequireActivity.getClass();
        y supportFragmentManager = contentListFragment.requireActivity().getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (qVarRequireActivity.isFinishing() || qVarRequireActivity.isDestroyed() || supportFragmentManager.F("CollabListDecisionDrawerFragment") != null) {
            return;
        }
        a aVar = new a(supportFragmentManager);
        int i = CollabListDecisionDrawerFragment.w;
        CollabListDecisionDrawerFragment collabListDecisionDrawerFragment = new CollabListDecisionDrawerFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("CollabListDecisionDrawerFragment.ArgKeys.IsUserCollaborator", this.a);
        collabListDecisionDrawerFragment.setArguments(bundle);
        aVar.j(0, collabListDecisionDrawerFragment, "CollabListDecisionDrawerFragment", 1);
        aVar.h(true, true);
    }
}
