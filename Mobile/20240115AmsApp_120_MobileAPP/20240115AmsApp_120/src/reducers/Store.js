
//Redux
import { createStore, combineReducers, applyMiddleware } from 'redux';
import ReduxThunk from 'redux-thunk';
import { composeWithDevTools } from 'redux-devtools-extension';
//Reducer
import { ApikyReducer } from './apiky/apikyReducer';

const rootReducer = combineReducers({
    apiky: ApikyReducer,
});
const store = createStore(rootReducer, composeWithDevTools(applyMiddleware(ReduxThunk)));
//const store =createStore(ApikyReducer);
export default store;