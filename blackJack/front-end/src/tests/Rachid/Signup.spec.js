import {mount} from '@vue/test-utils'
import signupComponent from "@/components/authentication/SignupComponent";
import {SessionService} from "@/services/session-service";

describe('SignupComponent.vue', function (){
    let wrapper;
    let signUpMock;

    beforeEach(function (){
        let theSessionService = new SessionService()
        wrapper = mount(signupComponent, {
            provide:{
                'sessionService': theSessionService
            }
        });
        signUpMock = jest.spyOn(wrapper.vm, 'signUp')

    })

    it('sign up method called', async function () {

        // fill in the forms
        const displayName = wrapper.find('#name');
        const email = wrapper.find('#email');
        const password = wrapper.find('#password');
        const confirmPassword = wrapper.find('#confirm');

        await displayName.setValue('FirstUser88');
        await email.setValue('test-email@hva.nl');
        await password.setValue('Welcome123!');
        await confirmPassword.setValue('Welcome123!');

        // form submit
        const form = wrapper.find('form')
        await form.trigger('submit.prevent')

        // expect signUp to be called
        expect(signUpMock).toHaveBeenCalled()
        expect(wrapper.vm.isPasswordValid, "Password should be true").toBeTruthy()

    });

    it('can prevent form submit on invalid password match', async function(){
        // fill in the forms
        const displayName = wrapper.find('#name');
        const email = wrapper.find('#email');
        const password = wrapper.find('#password');
        const confirmPassword = wrapper.find('#confirm');

        // set the values
        await displayName.setValue('SecondUser99');
        await email.setValue('test-email@hva.nl');
        await password.setValue('Welcome123!');
        await confirmPassword.setValue('Welcome1');

        // form submit
        const form = wrapper.find('form')
        await form.trigger('submit.prevent')

        expect(wrapper.vm.isPasswordValid).toBeFalsy()
        expect(wrapper.vm.message).toBe("Password and confirm password are not the same")
    })
})