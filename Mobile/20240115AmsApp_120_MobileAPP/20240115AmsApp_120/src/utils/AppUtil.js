import NetInfo from "@react-native-community/netinfo";
import Tts from 'react-native-tts';
import moment from 'moment';
export class AppUtil {



    async isNetworkAvailable() {
        const response = await NetInfo.fetch();
        return response.isConnected;
    }

    //const isConnected = await AppUtil.isNetworkAvailable()
    ////////// text to spleech
    textToSpleech( text ){
        Tts.speak(text);

    }

    ////date format dd/mm/yyyy
    dataFormatter(date){
        moment(date).format('YYYY/MM/DD');
    }




}