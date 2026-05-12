package es.uniovi.reflection.sec_56;

import org.omg.CosNaming.*;
import org.omg.CORBA.*;

public abstract class CustomAbstractNamingContextImpl implements NamingContext {

    @Override
    public void bind(NameComponent[] n, org.omg.CORBA.Object obj) {
        System.out.println("bind from abstract class");
    }

    @Override
    public void bind_context(NameComponent[] n, NamingContext nc) {
    }

    @Override
    public NamingContext new_context() {
        return null;
    }

    @Override
    public NamingContext bind_new_context(NameComponent[] n) {
        return null;
    }

    @Override
    public org.omg.CORBA.Object resolve(NameComponent[] n) {
        return null;
    }

    @Override
    public void unbind(NameComponent[] n) {
    }

    @Override
    public void rebind(NameComponent[] n, org.omg.CORBA.Object obj) {
    }

    @Override
    public void rebind_context(NameComponent[] n, NamingContext nc) {
    }

    @Override
    public void destroy() {
    }

    @Override
    public void list(int how_many, BindingListHolder bl, BindingIteratorHolder bi) {
        bl.value = new Binding[0];
        bi.value = null;
    }

    // Methods inherited from org.omg.CORBA.Object

    @Override
    public Request _create_request(Context ctx, String operation, NVList arg_list, NamedValue result) {
        return null;
    }

    @Override
    public Request _create_request(Context ctx, String operation, NVList arg_list, NamedValue result, ExceptionList exclist, ContextList ctxlist) {
        return null;
    }

    @Override
    public org.omg.CORBA.Object _duplicate() {
        return this;
    }

    @Override
    public DomainManager[] _get_domain_managers() {
        return new DomainManager[0];
    }

    @Override
    public org.omg.CORBA.Object _get_interface_def() {
        return null;
    }

    @Override
    public Policy _get_policy(int policy_type) {
        return null;
    }

    @Override
    public int _hash(int maximum) {
        return 0;
    }

    @Override
    public boolean _is_a(String repository_id) {
        return false;
    }

    @Override
    public boolean _is_equivalent(org.omg.CORBA.Object other) {
        return false;
    }

    @Override
    public boolean _non_existent() {
        return false;
    }

    @Override
    public void _release() {
    }

    @Override
    public Request _request(String operation) {
        return null;
    }

    @Override
    public org.omg.CORBA.Object _set_policy_override(Policy[] policies, SetOverrideType set_add) {
        return this;
    }
}
