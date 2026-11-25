package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.connections.integrations.permission.ConnectPermissionPromptFragment;
import com.alltrails.alltrails.community.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;
import com.alltrails.alltrails.community.connections.integrations.suggestions.ConnectSuggestionsFragment;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.list.createactivity.CreateListFragment;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsActivity;
import com.alltrails.alltrails.ui.settings.contacts.remove.RemoveContactsFragment;
import com.alltrails.alltrails.ui.settings.contacts.sync.ContactSettingsFragment;
import com.google.android.material.textfield.TextInputEditText;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lw5 implements d610 {
    public static final lw5 b = new lw5(0);
    public static final lw5 c = new lw5(1);
    public static final lw5 d = new lw5(2);
    public static final lw5 e = new lw5(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ lw5(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        switch (this.a) {
            case 0:
                ConnectPermissionPromptFragment connectPermissionPromptFragment = (ConnectPermissionPromptFragment) fragment;
                connectPermissionPromptFragment.getClass();
                j16 j16Var = connectPermissionPromptFragment.b;
                if (j16Var != null) {
                    j16Var.a.X();
                    return;
                } else {
                    Intrinsics.l("connectionsNavigation");
                    throw null;
                }
            case 1:
                ConnectPermissionPromptFragment connectPermissionPromptFragment2 = (ConnectPermissionPromptFragment) fragment;
                connectPermissionPromptFragment2.getClass();
                ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig = (ConnectionIntegrationsFragmentConfig) connectPermissionPromptFragment2.h.getValue();
                if (connectionIntegrationsFragmentConfig != null) {
                    if (connectionIntegrationsFragmentConfig instanceof ConnectionIntegrationsFragmentConfig.Contacts) {
                        try {
                            connectPermissionPromptFragment2.g.a(Unit.a, null);
                            return;
                        } catch (ActivityNotFoundException e2) {
                            y.b("ContactsPermissionPromptFragment", "No activity available to pick contacts", e2);
                            return;
                        }
                    }
                    if (connectionIntegrationsFragmentConfig instanceof ConnectionIntegrationsFragmentConfig.Facebook) {
                        Context contextRequireContext = connectPermissionPromptFragment2.requireContext();
                        contextRequireContext.getClass();
                        y childFragmentManager = connectPermissionPromptFragment2.getChildFragmentManager();
                        childFragmentManager.getClass();
                        gw5 gw5Var = new gw5(connectPermissionPromptFragment2, (byte) 1);
                        ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                        sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 4, confirmationDialogFragment);
                        confirmationDialogFragment.g0(contextRequireContext.getString(R.string.connect_facebook_rationale_title));
                        confirmationDialogFragment.c0(contextRequireContext.getString(R.string.connect_facebook_rationale_description));
                        confirmationDialogFragment.f0(contextRequireContext.getString(R.string.connect_contacts_continue));
                        String string = contextRequireContext.getString(R.string.button_cancel);
                        string.getClass();
                        confirmationDialogFragment.d0(string);
                        confirmationDialogFragment.u = new kx50((Object) gw5Var, (byte) 21);
                        confirmationDialogFragment.b0(childFragmentManager, "ConfirmationDialogFragment");
                        return;
                    }
                }
                k530.a();
                return;
            case 2:
                ConnectSuggestionsFragment connectSuggestionsFragment = (ConnectSuggestionsFragment) fragment;
                connectSuggestionsFragment.getClass();
                j62.S(ut3.X(new Pair("contacts_permission_bundle_result", Boolean.TRUE)), connectSuggestionsFragment, "contacts_permission_result");
                j16 j16Var2 = connectSuggestionsFragment.b;
                if (j16Var2 != null) {
                    j16Var2.a.X();
                    return;
                } else {
                    Intrinsics.l("connectionsNavigation");
                    throw null;
                }
            case 3:
                ContactSettingsFragment contactSettingsFragment = (ContactSettingsFragment) fragment;
                contactSettingsFragment.getClass();
                mvv mvvVar = contactSettingsFragment.e;
                if (mvvVar == null) {
                    Intrinsics.l("settingsNavigator");
                    throw null;
                }
                mvvVar.e(R.string.contact_settings_remove_synced_contacts);
                RemoveContactsFragment removeContactsFragment = new RemoveContactsFragment();
                removeContactsFragment.setArguments(new Bundle(0));
                mvvVar.d(removeContactsFragment, "RemoveContactsFragment");
                return;
            case 4:
                fragment.getClass();
                fragment.requireActivity().finish();
                return;
            case 5:
                CreateListFragment createListFragment = (CreateListFragment) fragment;
                createListFragment.getClass();
                pt6 pt6Var = (pt6) z68.b(createListFragment.requireView());
                if (pt6Var == null) {
                    return;
                }
                TextInputEditText textInputEditText = pt6Var.w;
                textInputEditText.getClass();
                c8j.K(textInputEditText);
                return;
            default:
                fragment.getClass();
                q qVarRequireActivity = fragment.requireActivity();
                qVarRequireActivity.getClass();
                v2y v2yVar = gn.a;
                qVarRequireActivity.getClass();
                qVarRequireActivity.startActivityForResult(new Intent(qVarRequireActivity, (Class<?>) AllTrailsSettingsActivity.class), 901);
                return;
        }
    }
}
