package defpackage;

import android.content.Intent;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.content.ListId;
import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListFragment;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ifi implements d610 {
    public final ListId a;

    static {
        Parcelable.Creator<ListId> creator = ListId.CREATOR;
    }

    public ifi(ListId listId) {
        this.a = listId;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        CreateListFragment createListFragment = (CreateListFragment) fragment;
        createListFragment.getClass();
        q qVarRequireActivity = createListFragment.requireActivity();
        Intent intent = new Intent();
        intent.putExtra("created list id key", this.a);
        Unit unit = Unit.a;
        qVarRequireActivity.setResult(-1, intent);
        createListFragment.requireActivity().finish();
    }
}
