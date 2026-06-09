package ams.cms.services;

import java.util.List;

import ams.cms.model.MultiCurrencyWalletAccountMaster;

public interface MultiCurrencyWalletAccountService {

	String generateMultiCurrencyAccountNumber(MultiCurrencyWalletAccountMaster multiCurrencyWalletAccountMaster);

	int createWalletAccountBasedOnCurrencyWise(List<MultiCurrencyWalletAccountMaster> listOfWalletAccountMasters);

}
