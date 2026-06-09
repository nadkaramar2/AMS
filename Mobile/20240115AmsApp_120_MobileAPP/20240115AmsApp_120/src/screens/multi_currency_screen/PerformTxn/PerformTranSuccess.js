import {
  StyleSheet, View, SafeAreaView, BackHandler, Text,
  ImageBackground, Alert, Dimensions, TouchableOpacity
} from 'react-native'
import React, { useEffect, useState } from 'react'

import COLORS from '../../../constants/colors';
import Button from '../../../components/Button';

import Loader from '../../../components/Loader';
import { StyleUtils } from '../../../utils/StyleUtils';

import STRING from '../../../constants/string';
import Topbar from '../../../components/Topbar';
import Input from '../../../components/Input';
import { StorageUtils } from '../../../utils/StorageUtils';
import { DataTable } from 'react-native-paper';
import { ScrollView } from 'react-native';

const { width, height } = Dimensions.get('window');
var storageUtil = new StorageUtils();

const PerformTranSuccess = (props) => {


  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);


  const [loading, setLoading] = useState(false);
  const goToDashboard = () => {
    props.navigation.navigate('Root');
  };
  const onPressPerformTxn = () => {
    props.navigation.navigate('PerformTxnScreen');

  };
  const onPressOk = () => {
    props.navigation.navigate('Root');
  };
  const data = props.route.params.txnSuccess;
  console.log(data);
  //const data =  [{"feeAmount": 2, "gstAmount": 0.04, "sweepInAmount": "1.05", "sweepInCurrencyCode": "BDT", "sweepOutAmount": "0.01", "sweepOutCurrencyCode": "AUD", "sweepOutCurrencyValue": "0.01", "tranId": "23361176515999300477"}]


  return (
    <SafeAreaView>
      <Loader visible={loading} />
      <ImageBackground
        source={require('../../../assets/images/brv.png')}
        style={{ position: 'absolute', height: height, width: width, marginBottom: -10, marginStart: 10 }}
      />
      <View style={StyleUtils.box}>
        <View style={StyleUtils.topContainer}
        >
          <Topbar
            visible={false}
            onPress={goToDashboard}
          />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ padding: 10, marginEnd: 10, flex: 1 }}>
            <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>Transaction Successful</Text>
            <View style={styles.mainBodyContainer}>
              {
                data.flag === "true" ?

                  <>
                    <ScrollView horizontal>

                      <DataTable style={{ marginTop: 20 }}>
                        <DataTable.Header>
                          <DataTable.Title style={{ width: 100, backgroundColor: COLORS.darkLight, borderWidth: 1, justifyContent: 'center' }} numberOfLines={4}><Text style={styles.text}>From Currency</Text></DataTable.Title>
                          <DataTable.Title style={{ width: 100, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={5}><Text style={styles.text}>To Currency</Text></DataTable.Title>
                          <DataTable.Title style={{ width: 100, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={5}><Text style={styles.text}>Rate</Text></DataTable.Title>
                          <DataTable.Title style={{ width: 150, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={5}><Text style={styles.text}>In Amount</Text></DataTable.Title>
                          <DataTable.Title style={{ width: 150, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={5}><Text style={styles.text}>Out Amount</Text></DataTable.Title>
                          <DataTable.Title style={{ width: 100, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={5}><Text style={styles.text}>Fee</Text></DataTable.Title>
                          <DataTable.Title style={{ width: 100, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={5}><Text style={styles.text}>GST</Text></DataTable.Title>

                        </DataTable.Header>
                        <ScrollView>
                          <>
                            {
                              data.txnSuccess.map((data, index) => {
                                return (
                                  <>
                                    <DataTable.Row key={index}>
                                      <DataTable.Cell style={{ width: 100, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-start' }}><Text style={[styles.textTableHeader]}>{'\t'}{data.sweepOutCurrencyCode}</Text></DataTable.Cell>
                                      <DataTable.Cell style={{ width: 100, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-start' }} ><Text style={styles.textTableHeader}>{'\t'}{data.sweepInCurrencyCode + ' '}</Text></DataTable.Cell>
                                      <DataTable.Cell style={{ width: 100, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-end' }} ><Text style={styles.textTableHeader}>{data.sweepOutCurrencyValue + ' '}</Text></DataTable.Cell>

                                      <DataTable.Cell style={{ width: 150, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-end' }}><Text style={styles.textTableHeader}>{data.sweepOutAmount + ' '}</Text></DataTable.Cell>
                                     
                                      <DataTable.Cell style={{ width: 150, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-end' }}><Text style={styles.textTableHeader}>{data.sweepInAmount + ' '}</Text></DataTable.Cell>
                                      <DataTable.Cell style={{ width: 100, width: 100, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-end' }}><Text style={styles.textTableHeader}>{data.feeAmount + ' '}</Text></DataTable.Cell>
                                      <DataTable.Cell style={{ width: 100, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'flex-end' }}><Text style={styles.textTableHeader}>{data.gstAmount + ' '}</Text></DataTable.Cell>

                                    </DataTable.Row>


                                  </>
                                )
                              })
                            }
                          </>
                        </ScrollView>


                      </DataTable>
                    </ScrollView>
                  </>

                  :
                  <>
                    <Input

                      label={"Requested Amount"}

                      value={data.reqAmount}
                      editable={false}

                    />
                  </>
              }








            </View>
            <View style={{
              flexDirection: 'row',
              justifyContent: 'space-between'
            }}
            >
              <View style={{ width: '60%' }}>
                <Button title={"Perform Transaction"} onPress={() => { onPressPerformTxn() }} />
              </View>
              <View style={{ width: '30%' }} >
                <Button title={"OK"} onPress={() => { onPressOk() }} />
              </View>



            </View>

          </View>

        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>


    </SafeAreaView>
  )
}

export default PerformTranSuccess

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  mainBodyContainer: {
    flex: 1,
    marginTop: 50
  },
  textTableHeader: {
    color: COLORS.black,
    fontWeight: '500',


  }
})