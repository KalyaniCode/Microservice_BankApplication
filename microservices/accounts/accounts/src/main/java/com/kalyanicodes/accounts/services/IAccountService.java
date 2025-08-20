package com.kalyanicodes.accounts.services;

import com.kalyanicodes.accounts.dto.CustomerDto;

public interface IAccountService {
/*
*
* @param customerDto - CustomerDto object
* */
    void createAccount(CustomerDto customerDto);

    CustomerDto fetchAccount(String MobileNumber);

    Boolean updateAccount(CustomerDto customerDto);

    Boolean deleteAccount(String mobileNumber);


}
