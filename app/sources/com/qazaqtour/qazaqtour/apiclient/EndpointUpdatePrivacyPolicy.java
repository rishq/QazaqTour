package com.qazaqtour.qazaqtour.apiclient;

import com.google.gson.annotations.SerializedName;
import defpackage.g420;
import defpackage.lbt;
import defpackage.mro;
import defpackage.pqp;
import defpackage.sf3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\nJ*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointUpdatePrivacyPolicy;", "", "", "userRemoteId", "Lcom/qazaqtour/qazaqtour/apiclient/EndpointUpdatePrivacyPolicy$UpdatePrivacyPolicyRequest;", "request", "Llbt;", "", "updatePrivacyPolicy", "(JLcom/qazaqtour/qazaqtour/apiclient/EndpointUpdatePrivacyPolicy$UpdatePrivacyPolicyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "UpdatePrivacyPolicyRequest", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointUpdatePrivacyPolicy {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointUpdatePrivacyPolicy$UpdatePrivacyPolicyRequest;", "", "Lg420;", "policy", "", "applyBulk", "<init>", "(Lg420;Z)V", "Lg420;", "getPolicy", "()Lg420;", "Z", "getApplyBulk", "()Z", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class UpdatePrivacyPolicyRequest {
        public static final int $stable = 8;

        @SerializedName("apply_bulk")
        private final boolean applyBulk;

        @SerializedName("policy")
        private final g420 policy;

        public UpdatePrivacyPolicyRequest(g420 g420Var, boolean z) {
            g420Var.getClass();
            this.policy = g420Var;
            this.applyBulk = z;
        }

        public final boolean getApplyBulk() {
            return this.applyBulk;
        }

        public final g420 getPolicy() {
            return this.policy;
        }
    }

    @mro("community/users/{userRemoteId}/privacy_policy")
    Object updatePrivacyPolicy(@pqp("userRemoteId") long j, @sf3 UpdatePrivacyPolicyRequest updatePrivacyPolicyRequest, Continuation<? super lbt<Unit>> continuation);
}
